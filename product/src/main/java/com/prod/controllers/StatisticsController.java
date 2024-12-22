package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.StatisticDTO;
import com.prod.facades.IStatisticsFacade;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/api/statistic")
public class StatisticsController extends Controller<StatisticDTO> {
    @Autowired
    private IStatisticsFacade statisticsFacade;

    @Override
    public ResponseEntity<ResponseObject<List<StatisticDTO>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<StatisticDTO>>> serverErrors() {
        return null;
    }

    @GetMapping("/inRange")
    public ResponseEntity<ResponseObject<Page<StatisticDTO>>> inRange(@RequestParam(defaultValue = "1") int page,
                                                                      @RequestParam(defaultValue = "10") int size,
                                                                      @RequestParam(defaultValue = "null") String startStr,
                                                                      @RequestParam(defaultValue = "null") String endStr,
                                                                      HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null)
                return ResponseEntity.badRequest().body(
                        ResponseObject.<Page<StatisticDTO>>builder()
                                .message(NOT_FOUND_ACCOUNT)
                                .build()
                );
            if (!accountDTO.getRole().getName().equals("ADMIN"))
                return ResponseEntity.badRequest().body(
                        ResponseObject.<Page<StatisticDTO>>builder()
                                .message(NOT_OWNER)
                                .build()
                );
            LocalDateTime start, end;
            if (!Objects.equals(startStr, "null") && !Objects.equals(endStr, "null")) {
                start = LocalDateTime.parse(startStr);
                end = LocalDateTime.parse(endStr);
            } else if (!Objects.equals(startStr, "null") && Objects.equals(endStr, "null")) {
                start = LocalDateTime.parse(startStr);
                end = start.plusMonths(1);
            } else if (Objects.equals(startStr, "null") && !Objects.equals(endStr, "null")) {
                end = LocalDateTime.parse(endStr);
                start = end.minusMonths(1);
            } else {
                start = LocalDateTime.now().minusMonths(1);
                end = LocalDateTime.now();
            }
            Page<StatisticDTO> dtos = statisticsFacade.getAllStatistics(page, size, start, end);
            if (dtos.isEmpty()){
                return ResponseEntity.badRequest().body(
                        ResponseObject.<Page<StatisticDTO>>builder()
                                .message("Khong tim thay hoa don nao trong khoang " + start + " den " + end)
                                .build()
                );
            } else
                return ResponseEntity.ok().body(
                        ResponseObject.<Page<StatisticDTO>>builder()
                                .data(dtos)
                                .message("Da tim thay cac hoa don trong khoang " + start + " den " + end)
                                .isSuccess(true)
                                .build()
                );
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseObject.<Page<StatisticDTO>>builder()
                            .message(SERVER_ERROR)
                            .build()
            );
        }
    }
}
