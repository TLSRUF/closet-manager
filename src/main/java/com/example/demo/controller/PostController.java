package com.example.demo.controller;

import com.example.demo.dto.OutfitDto;
import com.example.demo.dto.PostDto;
import com.example.demo.service.OutfitService;
import com.example.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private OutfitService outfitService;

    @GetMapping("/list")
    public String listPosts(Model model) {
        List<PostDto> postList = postService.getAllPosts();
        model.addAttribute("postList", postList);
        return "post/list";
    }

    @GetMapping("/add")
    public String addPostForm(Model model) {
        model.addAttribute("post", new PostDto());
        List<OutfitDto> outfitList = outfitService.getAllOutfits();
        model.addAttribute("outfitList", outfitList);
        return "post/add";
    }

    @PostMapping("/add")
    public String addPost(@ModelAttribute PostDto postDto) {
        postService.savePost(postDto);
        return "redirect:/post/list";
    }

    @GetMapping("/edit/{id}")
    public String editPostForm(@PathVariable Long id, Model model) {
        postService.getPostById(id).ifPresent(postDto -> model.addAttribute("post", postDto));
        List<OutfitDto> outfitList = outfitService.getAllOutfits();
        model.addAttribute("outfitList", outfitList);
        return "post/edit";
    }

    @PostMapping("/edit/{id}")
    public String updatePost(@PathVariable Long id, @ModelAttribute PostDto postDto) {
        postService.updatePost(id, postDto);
        return "redirect:/post/list";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/post/list";
    }
}
