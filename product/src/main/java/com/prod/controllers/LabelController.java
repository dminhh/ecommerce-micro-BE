package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.LabelDTO;
import com.prod.facades.ILabelFacade;
import com.prod.models.products.Label;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/label")
public class LabelController extends Controller<Label> implements IController<Label, LabelDTO> {
    @Autowired
    private ILabelFacade labelFacade;

    @Override
    @PostMapping("/create")
    public ResponseEntity<ResponseObject<Label>> createObject(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().getName().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        labelFacade.createLabel(label)
                );
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @Override
    @PostMapping("/update")
    public ResponseEntity<ResponseObject<Label>> updateObject(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().getName().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        labelFacade.updateLabel(label)
                );
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            return serverError(e);
        }
    }


    @GetMapping("/find")
    public ResponseEntity<ResponseObject<Page<Label>>> getAllLabelsByName(@RequestParam(defaultValue = "1") int page,
                                                                          @RequestParam(defaultValue = "10") int limit,
                                                                          @RequestBody String name,
                                                                          HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    labelFacade.getAllLabelsByName(name, page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }

    @Override
    @GetMapping("/get")
    public ResponseEntity<ResponseObject<Label>> getObjectById(@RequestBody LabelDTO labelDTO, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().getName().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        labelFacade.getLabel(labelDTO)
                );
            } else
                return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> getAllObjects() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> getAllObjectsByName(String name, HttpServletRequest request) {
        return null;
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseObject<Page<Label>>> getAllLabels(@RequestParam(defaultValue = "1") int page,
                                                                    @RequestParam(defaultValue = "10") int limit) {
        try {
            return ResponseEntity.ok().body(
                    labelFacade.getAllLabels(page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }

    @Override
    @GetMapping("/delete")
    public ResponseEntity<ResponseObject<Boolean>> deleteObject(@RequestBody LabelDTO label, HttpServletRequest request) {
        try {
            return null;
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(SERVER_ERROR)
                            .build()
            );
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Label>>> serverErrors() {
        return null;
    }

    private ResponseEntity<ResponseObject<Page<Label>>> serverErrorP() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<Page<Label>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }
}
