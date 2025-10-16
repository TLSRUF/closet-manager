package com.example.demo.service;

import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.entity.Outfit;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.OutfitRepository;
import com.example.demo.dto.PostDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OutfitRepository outfitRepository;

    public PostDto savePost(PostDto postDto) {
        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setCreatedAt(LocalDateTime.now());

        if (postDto.getUserId() != null) {
            userRepository.findById(postDto.getUserId()).ifPresent(post::setUser);
        }
        if (postDto.getOutfitId() != null) {
            outfitRepository.findById(postDto.getOutfitId()).ifPresent(post::setOutfit);
        }

        Post savedPost = postRepository.save(post);
        postDto.setId(savedPost.getId());
        postDto.setCreatedAt(savedPost.getCreatedAt());
        return postDto;
    }

    public List<PostDto> getAllPosts() {
        return postRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<PostDto> getPostById(Long id) {
        return postRepository.findById(id).map(this::convertToDto);
    }

    public PostDto updatePost(Long id, PostDto postDto) {
        return postRepository.findById(id).map(post -> {
            post.setTitle(postDto.getTitle());
            post.setContent(postDto.getContent());
            if (postDto.getUserId() != null) {
                userRepository.findById(postDto.getUserId()).ifPresent(post::setUser);
            }
            if (postDto.getOutfitId() != null) {
                outfitRepository.findById(postDto.getOutfitId()).ifPresent(post::setOutfit);
            }
            Post updatedPost = postRepository.save(post);
            return convertToDto(updatedPost);
        }).orElse(null);
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    private PostDto convertToDto(Post post) {
        PostDto dto = new PostDto();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        if (post.getUser() != null) {
            dto.setUserId(post.getUser().getId());
        }
        if (post.getOutfit() != null) {
            dto.setOutfitId(post.getOutfit().getId());
        }
        dto.setCreatedAt(post.getCreatedAt());
        return dto;
    }
}
