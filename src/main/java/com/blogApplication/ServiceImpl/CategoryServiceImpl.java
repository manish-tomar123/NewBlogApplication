package com.blogApplication.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogApplication.Entites.Categories;
import com.blogApplication.Exception.ResourceNotFoundException;
import com.blogApplication.Payload.CategoryDto;
import com.blogApplication.Payload.PostDto;
import com.blogApplication.Repository.CategoryRepo;
import com.blogApplication.Service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Categories cate = this.modelMapper.map(categoryDto, Categories.class);
        Categories addCategories =  this.categoryRepo.save(cate);
        return this.modelMapper.map(addCategories, CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
        Categories cate = this.categoryRepo.findById(categoryId)
        .orElseThrow(()-> new ResourceNotFoundException("category", "category id", categoryId));
        cate.setCategoryTitle(categoryDto.getCategoryTitle());
        cate.setCategoryDescription(categoryDto.getCategoryDescription());
        Categories updateCategories = this.categoryRepo.save(cate);
        return this.modelMapper.map(updateCategories, CategoryDto.class);
    }

    @Override
    public void deleteCategory(Integer categoryId) {
        Categories cate =  this.categoryRepo.findById(categoryId)
        .orElseThrow(()-> new ResourceNotFoundException("category", "category id", categoryId));
        this.categoryRepo.delete(cate);
    }

@Override
public CategoryDto getCategoryById(Integer categoryId) {
    Categories cate = this.categoryRepo.findById(categoryId)
        .orElseThrow(() -> new ResourceNotFoundException("category", "category id", categoryId));

    // Convert category to DTO
    CategoryDto dto = this.modelMapper.map(cate, CategoryDto.class);

    // Convert posts to PostDto and set them manually
    List<PostDto> postDtos = cate.getPosts().stream()
        .map(post -> this.modelMapper.map(post, PostDto.class))
        .collect(Collectors.toList());

    dto.setPosts(postDtos);

    return dto;
}


   @Override
    public List<CategoryDto> getAllCategories() {
    List<Categories> categories = this.categoryRepo.findAll();

    List<CategoryDto> categoryDtos = categories.stream()
        .map(category -> this.modelMapper.map(category, CategoryDto.class))
        .collect(Collectors.toList());

        return categoryDtos;
    }

}
