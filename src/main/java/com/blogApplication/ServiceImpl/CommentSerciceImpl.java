package com.blogApplication.ServiceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogApplication.Entites.Comments;
import com.blogApplication.Entites.Post;
import com.blogApplication.Exception.ResourceNotFoundException;
import com.blogApplication.Payload.CommentDto;
import com.blogApplication.Repository.CommentRepo;
import com.blogApplication.Repository.PostRepo;
import com.blogApplication.Service.CommentService;

@Service
public class CommentSerciceImpl implements CommentService {

    @Autowired
    private CommentRepo commentRepo;
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CommentDto createComment(CommentDto commentDto, Integer postId) {
        Post post = this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post", "post id", postId));
        Comments comments = this.modelMapper.map(commentDto,Comments.class);
        comments.setPost(post);
        Comments savedComment = this.commentRepo.save(comments);
        return this.modelMapper.map(savedComment, CommentDto.class);
    }

    @Override
    public void deleteComment(Integer commentId) {
        Comments comment = this.commentRepo.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("comment", "comment id", commentId));
        this.commentRepo.delete(comment);
    }

    @Override
    public List<CommentDto> getAllComments() {
        List<Comments> comments = this.commentRepo.findAll();

        List<CommentDto> commentDtos = comments.stream()
        .map(comment -> this.modelMapper.map(comment, CommentDto.class))
        .collect(Collectors.toList());

        return commentDtos;
     }

}
