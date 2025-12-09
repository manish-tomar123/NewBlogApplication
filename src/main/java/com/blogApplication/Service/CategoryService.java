package com.blogApplication.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blogApplication.Payload.CategoryDto;

@Service
public interface CategoryService {

    //create category
    CategoryDto createCategory(CategoryDto categoryDto);

    //update category
    CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);

    //delete category
    void deleteCategory(Integer categoryId);

    //get single category
    CategoryDto getCategoryById(Integer categoryId);

    //get all categories
    List<CategoryDto> getAllCategories();
}
