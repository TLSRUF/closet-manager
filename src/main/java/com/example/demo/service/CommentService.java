package com.example.demo.service;

import com.example.demo.entity.Comment;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.CommentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    public CommentDto saveComment(CommentDto commentDto) {
        Comment comment = new Comment();
        comment.setContent(commentDto.getContent());
        comment.setCreatedAt(LocalDateTime.now());

        if (commentDto.getUserId() != null) {
            userRepository.findById(commentDto.getUserId()).ifPresent(comment::setUser);
        }
        if (commentDto.getPostId() != null) {
            postRepository.findById(commentDto.getPostId()).ifPresent(comment::setPost);
        }

        Comment savedComment = commentRepository.save(comment);
        commentDto.setId(savedComment.getId());
        commentDto.setCreatedAt(savedComment.getCreatedAt());
        return commentDto;
    }

    public List<CommentDto> getAllComments() {
        return commentRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<CommentDto> getCommentById(Long id) {
        return commentRepository.findById(id).map(this::convertToDto);
    }

    public CommentDto updateComment(Long id, CommentDto commentDto) {
        return commentRepository.findById(id).map(comment -> {
            comment.setContent(commentDto.getContent());
            if (commentDto.getUserId() != null) {
                userRepository.findById(commentDto.getUserId()).ifPresent(comment::setUser);
            }
            if (commentDto.getPostId() != null) {
                postRepository.findById(commentDto.getPostId()).ifPresent(comment::setPost);
            }
            Comment updatedComment = commentRepository.save(comment);
            return convertToDto(updatedComment);
        }).orElse(null);
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

    private CommentDto convertToDto(Comment comment) {
        CommentDto dto = new CommentDto();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        if (comment.getUser() != null) {
            dto.setUserId(comment.getUser().getId());
        }
        if (comment.getPost() != null) {
            dto.setPostId(comment.getPost().getId());
        }
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}
