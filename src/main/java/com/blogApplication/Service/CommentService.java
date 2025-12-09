package com.blogApplication.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blogApplication.Payload.CommentDto;

@Service
public interface CommentService {

    CommentDto createComment(CommentDto commentDto, Integer postId);

    void deleteComment(Integer commentId);

    
    List<CommentDto> getAllComments();
}
