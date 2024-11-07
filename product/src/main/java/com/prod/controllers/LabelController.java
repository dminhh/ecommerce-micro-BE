package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.LabelDTO;
import com.prod.facades.ILabelFacade;
import com.prod.filters.JwtTokenService;
import com.prod.models.products.Label;
import com.prod.services.caches.IRedisProdService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/label")
public class LabelController extends IController<Label> {
    @Autowired
    private ILabelFacade labelFacade;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private IRedisProdService redisProdService;

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<Label>> createLabel(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO.getRole().getName().equals("OWNER")) {
                return ResponseEntity.ok().body(
                        labelFacade.createLabel(label)
                );
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverError();
        }
    }

    @PostMapping("/update")
    public ResponseEntity<ResponseObject<Label>> updateLabel(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO.getRole().getName().equals("OWNER")) {
                return ResponseEntity.ok().body(
                        labelFacade.updateLabel(label)
                );
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverError();
        }
    }
    @GetMapping("/find")
    public ResponseEntity<ResponseObject<List<Label>>> getLabels(@RequestBody String name, HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    labelFacade.getAllLabelsByName(name)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/get")
    public ResponseEntity<ResponseObject<Label>> getLabel(@RequestBody LabelDTO labelDTO, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO.getRole().getName().equals("OWNER")) {
                return ResponseEntity.ok().body(
                        labelFacade.getLabel(labelDTO)
                );
            } else
                return notOwner();
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverError();
        }
    }
    @GetMapping("/all")
    public ResponseEntity<ResponseObject<List<Label>>> getAllLabels(HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    labelFacade.getAllLabels()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/delete")
    public ResponseEntity<ResponseObject<Label>> deleteLabel(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO.getRole().getName().equals("OWNER")) {
                if (labelFacade.deleteLabel(label))
                    return ResponseEntity.ok().body(
                            ResponseObject.<Label>builder()
                                    .data(null)
                                    .message("Xoa label thanh cong")
                                    .isSuccess(true)
                                    .build()
                    );
                else
                    return ResponseEntity.badRequest().body(
                            ResponseObject.<Label>builder()
                                    .message("Xoa label khong thanh cong")
                                    .build()
                    );
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverError();
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Label>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }
}
