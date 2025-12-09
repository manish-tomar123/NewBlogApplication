package com.blogApplication.Payload;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

    
    private Integer categoryId;

    @NotBlank
    @Size(min = 4, message = "Category title must be min of 4 characters")
    private String categoryTitle;

    @NotBlank
    @Size(min = 10, message = "Category description must be min of 10 characters")
    private String categoryDescription;

    private List<PostDto> posts; 
}
