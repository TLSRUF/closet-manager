package com.example.demo.controller;

import com.example.demo.dto.LikesDto;
import com.example.demo.dto.PostDto;
import com.example.demo.service.LikesService;
import com.example.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/likes")
public class LikesController {

    @Autowired
    private LikesService likesService;

    @Autowired
    private PostService postService;

    @GetMapping("/list")
    public String listLikes(Model model) {
        List<LikesDto> likesList = likesService.getAllLikes();
        model.addAttribute("likesList", likesList);
        return "likes/list";
    }

    @GetMapping("/add")
    public String addLikesForm(Model model) {
        model.addAttribute("likes", new LikesDto());
        List<PostDto> postList = postService.getAllPosts();
        model.addAttribute("postList", postList);
        return "likes/add";
    }

    @PostMapping("/add")
    public String addLikes(@ModelAttribute LikesDto likesDto) {
        likesService.saveLikes(likesDto);
        return "redirect:/likes/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteLikes(@PathVariable Long id) {
        likesService.deleteLikes(id);
        return "redirect:/likes/list";
    }
}
