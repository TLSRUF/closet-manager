package com.example.demo.service;

import com.example.demo.entity.Likes;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repository.LikesRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.LikesDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LikesService {

    @Autowired
    private LikesRepository likesRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    public LikesDto saveLikes(LikesDto likesDto) {
        Likes likes = new Likes();
        if (likesDto.getUserId() != null) {
            userRepository.findById(likesDto.getUserId()).ifPresent(likes::setUser);
        }
        if (likesDto.getPostId() != null) {
            postRepository.findById(likesDto.getPostId()).ifPresent(likes::setPost);
        }
        Likes savedLikes = likesRepository.save(likes);
        likesDto.setId(savedLikes.getId());
        return likesDto;
    }

    public List<LikesDto> getAllLikes() {
        return likesRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<LikesDto> getLikesById(Long id) {
        return likesRepository.findById(id).map(this::convertToDto);
    }

    public void deleteLikes(Long id) {
        likesRepository.deleteById(id);
    }

    private LikesDto convertToDto(Likes likes) {
        LikesDto dto = new LikesDto();
        dto.setId(likes.getId());
        if (likes.getUser() != null) {
            dto.setUserId(likes.getUser().getId());
        }
        if (likes.getPost() != null) {
            dto.setPostId(likes.getPost().getId());
        }
        return dto;
    }
}
