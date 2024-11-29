package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.CategoryDTO;
import com.prod.facades.ICategoryFacade;
import com.prod.models.details.Category;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/category")
public class CategoryController extends Controller<Category> implements IController<Category, CategoryDTO> {
    @Autowired
    private ICategoryFacade categoryFacade;

    @PostMapping("/create")
    @Override
    public ResponseEntity<ResponseObject<Category>> createObject(@RequestBody CategoryDTO categoryDTO,
                                                                   HttpServletRequest request){
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        categoryFacade.createCategory(categoryDTO)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }
    @Override
    @PostMapping("/update")
    public ResponseEntity<ResponseObject<Category>> updateObject(@RequestBody CategoryDTO categoryDTO,
                                                                   HttpServletRequest request){
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")){
                return ResponseEntity.ok().body(
                        categoryFacade.updateCategory(categoryDTO)
                );
            } else return notOwner();
        } catch (Exception e){
            return serverError(e);
        }
    }
    @Override
    public ResponseEntity<ResponseObject<List<Category>>> getAllObjects(){
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Category>>> getAllObjectsByName(String name, HttpServletRequest request) {
        return null;
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseObject<Page<Category>>> getAllCates(@RequestParam(defaultValue = "1") int page,
                                                                      @RequestParam(defaultValue = "10") int limit){
        try {
            return ResponseEntity.ok().body(
                    categoryFacade.getAllCategories(page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }
    @GetMapping("/find")
    public ResponseEntity<ResponseObject<Page<Category>>> getAllCatesByName(@RequestParam(defaultValue = "1") int page,
                                                                              @RequestParam(defaultValue = "10") int limit,
                                                                              @RequestBody String name,
                                                                              HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    categoryFacade.getCategoriesByName(name, page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<Category>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Category>>> serverErrors() {
        return null;
    }

    public ResponseEntity<ResponseObject<Page<Category>>> serverErrorP() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<Page<Category>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    @Override
    @PostMapping("/delete")
    public ResponseEntity<ResponseObject<Boolean>> deleteObject(@RequestBody CategoryDTO data, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(categoryFacade.deleteCategory(data));
            } else return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(NOT_OWNER)
                            .build()
            );
        } catch (Exception e){
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(SERVER_ERROR)
                            .build()
            );
        }
    }

    @Override
    @GetMapping("/get")
    public ResponseEntity<ResponseObject<Category>> getObjectById(@RequestBody CategoryDTO categoryDTO, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")){
                return ResponseEntity.ok().body(categoryFacade.getCategoryById(categoryDTO));
            } else return notOwner();
        } catch (Exception e){
            return serverError(e);
        }
    }

}
