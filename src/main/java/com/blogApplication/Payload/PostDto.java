package com.blogApplication.Payload;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {

    private Integer postId;

    private String title;

    private String content;

    private String image;

    private Date addedDate;

   // private CategoryDto categories;

   private Integer categoryId;

    private UserDto user;

    private Set<CommentDto> comments = new HashSet<>();


}
