package com.prod.facades.impl;

import com.prod.chains.Chain;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.chains.getOrders.CheckIfReviewed;
import com.prod.chains.getOrders.GetProductByOrderProduct;
import com.prod.chains.getOrders.GetUserDetail;
import com.prod.facades.DTO.BillDTO;
import com.prod.facades.DTO.OrderDTO;
import com.prod.facades.DTO.OrderProductDTO;
import com.prod.facades.DTO.StatisticDTO;
import com.prod.facades.IStatisticsFacade;
import com.prod.models.ENUM.Bill_Status;
import com.prod.models.orders.Bill;
import com.prod.models.orders.Order;
import com.prod.models.orders.Order_Product;
import com.prod.services.carts.IColorService;
import com.prod.services.carts.IColorSizeProductService;
import com.prod.services.carts.ISizeService;
import com.prod.services.orders.IBillService;
import com.prod.services.orders.IOrderProductService;
import com.prod.services.orders.IOrderService;
import com.prod.services.products.IImageService;
import com.prod.services.products.IProductService;
import com.prod.services.products.IReviewService;
import com.prod.utils.ConvertListPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsFacade implements IStatisticsFacade {
    @Autowired
    private IProductService productService;
    @Autowired
    private IColorService colorService;
    @Autowired
    private ISizeService sizeService;
    @Autowired
    private IColorSizeProductService cspService;
    @Autowired
    private IImageService imageService;
    @Autowired
    private IBillService billService;
    @Autowired
    private IReviewService reviewService;
    @Autowired
    private IOrderProductService orderProductService;
    @Autowired
    private IOrderService orderService;

    @Override
    public Page<StatisticDTO> getAllStatistics(int page, int size, LocalDateTime start, LocalDateTime end) {
        ConvertListPage<StatisticDTO> convertListPage = new ConvertListPage<>();
        // Lấy danh sách hóa đơn trong khoảng thời gian
        List<Bill> bills = billService.getBillsByStartAndEndDate(start, end, page, size);

        // Nhóm hóa đơn theo user_id
        Map<Integer, List<Bill>> groupedByUser = bills.stream()
                .collect(Collectors.groupingBy(b -> {
                    Optional<Order> order = orderService.getOrderById(b.getOrder_id());
                    return order.get().getUser_id();
                })); // user_id của hóa đơn

        // Tính toán thống kê cho từng user
        List<StatisticDTO> statistics = groupedByUser.entrySet().stream()
                .map(entry -> {
                    int userId = entry.getKey();
                    List<Bill> userBills = entry.getValue();

                    // Tính toán chi tiết
                    int productInCart = 0;  // sản phẩm trong giỏ hàng
                    int productOutCart = 0; // sản phẩm ngoài giỏ hàng
                    int billPaid = 0;       // hóa đơn đã thanh toán
                    int billUnPaid = 0;     // hóa đơn chưa thanh toán

                    for (Bill bill : userBills) {
                        // Kiểm tra trạng thái hóa đơn
                        if (bill.getStatus() == Bill_Status.DA_THANH_TOAN) {
                            billPaid++;
                        } else {
                            billUnPaid++;
                        }

                        // Tính số sản phẩm
                        List<OrderProductDTO> orderProducts = setupListOrderProductDTO(bill.getOrder_id());
                        for (OrderProductDTO product : orderProducts) {
                            if (bill.getStatus() == Bill_Status.CHUA_THANH_TOAN) {
                                productInCart += product.getQuantity();
                            } else {
                                productOutCart += product.getQuantity();
                            }
                        }
                    }
                    List<BillDTO> sortedBills = Objects.requireNonNull(getBillDTOsByBills(userBills))
                            .stream()
                            .sorted(Comparator.comparingLong(BillDTO::getTotal).reversed()) // Sắp xếp giảm dần theo tổng
                            .toList();
                    // Tổng số tiền theo người dùng
                    long total = 0;
                    for (BillDTO bill : sortedBills) {
                        total += bill.getTotal();
                    }
                    // Tạo DTO
                    return StatisticDTO.builder()
                            .start(start)
                            .end(end)
                            .userId(userId)
                            .user(userBills.get(0).getUser()) // Tên user (giả định tất cả các hóa đơn của user có cùng tên)
                            .total(total)
                            .productInCart(productInCart)
                            .productOutCart(productOutCart)
                            .billPaid(billPaid)
                            .billUnPaid(billUnPaid)
                            .bills(sortedBills)
                            .build();
                })
                .toList();

        // Chuyển đổi sang Page
        return convertListPage.listToPage(statistics, page, size);
    }

    private List<BillDTO> getBillDTOsByBills(List<Bill> bills) {
        List<BillDTO> res = new ArrayList<>();
        for (Bill bill : bills) {
            res.add(getBillDTO(orderService.getOrderById(bill.getOrder_id()).get(), bill));
        }
        return res;
    }

    private ChainDataDTO<OrderDTO> getOrderDTO(Order order) {
        List<OrderProductDTO> orderProductDTOS = setupListOrderProductDTO(order.getId());
        ChainDataDTO<OrderDTO> dto = ChainDataDTO.<OrderDTO>builder()
                .value(OrderDTO.builder()
                        //order
                        .id(order.getId())
                        .status(order.getStatus())
                        .date(order.getDate())
                        //user
                        .user_id(order.getUser_id())
                        //products
                        .products(orderProductDTOS)
                        .build())
                .build();
        Chain<OrderDTO> chain = new Chain<OrderDTO>()
                .add(GetProductByOrderProduct.builder()
                        //get order product
                        //get product
                        .productService(productService)
                        .colorService(colorService)
                        .sizeService(sizeService)
                        .cspService(cspService)
                        .imageService(imageService)
                        .build())
                .add(GetUserDetail.builder()
                        .billService(billService)
                        .build())
                .add(CheckIfReviewed.builder()
                        .reviewService(reviewService)
                        .billService(billService)
                        .build());
        chain.execute(dto);
        long total = 0;
        if (dto.isSuccess()) {
            for (OrderProductDTO orderProductDTO : orderProductDTOS) {
                total += orderProductDTO.getQuantity() * orderProductDTO.getPrice();
            }
            dto.getValue().setTotal(total);
        }
        return dto;
    }

    private BillDTO getBillDTO(Order order, Bill bill) {
        ChainDataDTO<OrderDTO> orderDTO = getOrderDTO(order);
        return BillDTO.builder()
                .order_id(order.getId())
                .user(bill.getUser())
                .phone(bill.getPhone())
                .address(bill.getAddress())
                .id(bill.getId())
                .bill_status(bill.getStatus().toString())
                .products(orderDTO.getValue().getProducts())
                .total(orderDTO.getValue().getTotal())
                .order_status(orderDTO.getValue().getStatus())
                .dateTime(orderDTO.getValue().getDate())
                .build();
    }

    private List<OrderProductDTO> setupListOrderProductDTO(int id) {
        List<Order_Product> orderProducts = orderProductService.getOrderProductsByOrderId(id);
        List<OrderProductDTO> orderProductDTOS = new ArrayList<>();
        orderProducts.forEach(orderProduct -> {
            orderProductDTOS.add(
                    OrderProductDTO.builder()
                            .csp_id(orderProduct.getCsp_id())
                            .quantity(orderProduct.getQuantity())
                            .build()
            );
        });
        return orderProductDTOS;
    }
}
