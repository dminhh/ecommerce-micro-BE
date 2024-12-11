package com.prod.facades.impl;

import com.common.utils.ConvertJson;
import com.prod.chains.Chain;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.chains.createOrder.*;
import com.prod.facades.DTO.BillDTO;
import com.prod.facades.DTO.CSPCartDTO;
import com.prod.facades.DTO.OrderDTO;
import com.prod.facades.DTO.OrderProductDTO;
import com.prod.facades.IOrderFacade;
import com.prod.models.orders.Bill;
import com.prod.models.orders.Order;
import com.prod.models.orders.Order_Product;
import com.prod.services.carts.ICartProductService;
import com.prod.services.carts.IColorSizeProductService;
import com.prod.services.carts.ISmallQuantityService;
import com.prod.services.orders.IBillService;
import com.prod.services.orders.IOrderProductService;
import com.prod.services.orders.IOrderService;
import com.prod.services.products.IProductService;
import com.prod.utils.ConvertListPage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class OrderFacade implements IOrderFacade {
    @Autowired
    private IOrderService orderService;
    @Autowired
    private IOrderProductService orderProductService;
    @Autowired
    private ISmallQuantityService smallQuantityService;
    @Autowired
    private ICartProductService cartProductService;
    @Autowired
    private IProductService productService;
    @Autowired
    private IColorSizeProductService cspService;
    @Autowired
    private IBillService billService;
    @Autowired
    private ConvertJson convertJson;
    @Override
    public void createOrder(OrderDTO orderDTO) {
        Order order = orderService.createOrder(
                Order.builder()
                        .user_id(orderDTO.getUser_id())
                        .create_at(LocalDateTime.now())
                        .update_at(LocalDateTime.now())
                        .date(LocalDateTime.now())
                        .build()
        );
        //create order product
        for (OrderProductDTO dto : orderDTO.getProducts()) {
            ChainDataDTO<CSPCartDTO> data = ChainDataDTO.<CSPCartDTO>builder()
                    .value(CSPCartDTO.builder()
                            .cart_product_id(dto.getCart_product_id())
                            .order_id(order.getId())
                            .build())
                    .addressId(orderDTO.getAddress_id())
                    .userId(orderDTO.getUser_id())
                    .userEmail(orderDTO.getUser_email())
                    .build();
            Chain<CSPCartDTO> chain = new Chain<CSPCartDTO>()
                    .add(new GetCartCSPById(cartProductService))
                    .add(new GetCSPById(cspService))
                    .add(new GetProductById(productService))
                    .add(new CheckIfCSPEnough(smallQuantityService))
                    .add(new CreateOrderProductIfTrue(orderProductService));
            chain.execute(data);
            if (!data.isSuccess()) {
                log.error(data.getMessage());
            } else {
                log.info("Dat hang thanh cong");
                long total = order.getTotal();
                order.setTotal(total + data.getValue().getQuantity() * data.getValue().getPrice());
            }
        }
        order.setUpdate_at(LocalDateTime.now());
        orderService.createOrder(order);
        billService.createBill(
                Bill.builder()
                        .address_id(orderDTO.getAddress_id())
                        .order_id(order.getId())
                        .build()
        );
    }

    @Override
    public BillDTO updateBill(BillDTO billDTO){
        Bill nBill = billService.createBill(
                Bill.builder()
                        .id(billDTO.getId())
                        .update_at(LocalDateTime.now())
                        .address_id(billDTO.getAddress_id())
                        .build()
        );
        return BillDTO.builder()
                        .id(nBill.getId())
                        .order_id(nBill.getOrder_id())
                        .bill_status(billDTO.getBill_status())
                        .address_id(nBill.getAddress_id())
                        .build();
    }

    @Override
    public Page<OrderDTO> getOrdersByUserId(int userId, int page, int limit) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        List<OrderDTO> res = new ArrayList<>();
        for (Order order : orders) {
            List<Order_Product> orderProducts = orderProductService.getOrderProductsByOrderId(order.getId());
            List<OrderProductDTO> orderProductDTOS = new ArrayList<>();
            orderProducts.stream().forEach(orderProduct -> {
                orderProductDTOS.add(
                        OrderProductDTO.builder()
                                .cart_product_id(orderProduct.getCart_product_id())
                                .build()
                );
            });
            Optional<Bill> bill = billService.getBillByOrderId(order.getId());
            res.add(
                    OrderDTO.builder()
                            .id(order.getId())
                            .user_id(order.getUser_id())
                            .address_id(bill.get().getAddress_id())
                            .products(orderProductDTOS)
                            .build()
            );
        }
        ConvertListPage<OrderDTO> convertListPage = new ConvertListPage<>();
        return convertListPage.listToPage(res, page, limit);
    }

    @Override
    public Page<BillDTO> getBillsByUserId(int userId, int page, int limit) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        List<BillDTO> res = new ArrayList<>();
        for (Order order : orders) {
            Optional<Bill> bill = billService.getBillByOrderId(order.getId());
            bill.ifPresent(value -> res.add(
                    BillDTO.builder()
                            .order_id(order.getId())
                            .address_id(value.getAddress_id())
                            .bill_status(value.getStatus().toString())
                            .build()
            ));
        }
        ConvertListPage<BillDTO> convertListPage = new ConvertListPage<>();
        return convertListPage.listToPage(res, page, limit);
    }
}
