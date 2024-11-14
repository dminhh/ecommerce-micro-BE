package com.prod.services.details;

import com.prod.models.details.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ICategoryService {
    //create
    Category createCategory(Category category);
    List<Category> createCategories(List<Category> categories);
    //get
    Optional<Category> getCategoryById(int id);
    List<Category> getCategoriesByName(String name);
    List<Category> getAllCategories();
    Optional<Category> getCategoryByName(String name);
    Optional<Category> getCategoryByCode(String code);
    //delete
    void deleteCategoryById(int id);
    void deleteCategory(Category category);
}
