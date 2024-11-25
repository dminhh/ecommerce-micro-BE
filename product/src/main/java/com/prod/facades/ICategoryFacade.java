package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.CategoryDTO;
import com.prod.models.details.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ICategoryFacade {
    ResponseObject<Category> createCategory(CategoryDTO categoryDTO);
    ResponseObject<Category> updateCategory(CategoryDTO categoryDTO);
    ResponseObject<Boolean> deleteCategory(CategoryDTO categoryDTO);
    ResponseObject<Category> getCategoryById(CategoryDTO categoryDTO);
    ResponseObject<List<Category>> getAllCategories();
    ResponseObject<List<Category>> getCategoriesByName(String name);
}
