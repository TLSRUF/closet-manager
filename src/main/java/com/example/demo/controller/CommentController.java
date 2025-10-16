package com.example.demo.controller;

import com.example.demo.dto.CommentDto;
import com.example.demo.dto.PostDto;
import com.example.demo.service.CommentService;
import com.example.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private PostService postService;

    @GetMapping("/list")
    public String listComments(Model model) {
        List<CommentDto> commentList = commentService.getAllComments();
        model.addAttribute("commentList", commentList);
        return "comment/list";
    }

    @GetMapping("/add")
    public String addCommentForm(Model model) {
        model.addAttribute("comment", new CommentDto());
        List<PostDto> postList = postService.getAllPosts();
        model.addAttribute("postList", postList);
        return "comment/add";
    }

    @PostMapping("/add")
    public String addComment(@ModelAttribute CommentDto commentDto) {
        commentService.saveComment(commentDto);
        return "redirect:/comment/list";
    }

    @GetMapping("/edit/{id}")
    public String editCommentForm(@PathVariable Long id, Model model) {
        commentService.getCommentById(id).ifPresent(commentDto -> model.addAttribute("comment", commentDto));
        List<PostDto> postList = postService.getAllPosts();
        model.addAttribute("postList", postList);
        return "comment/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateComment(@PathVariable Long id, @ModelAttribute CommentDto commentDto) {
        commentService.updateComment(id, commentDto);
        return "redirect:/comment/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return "redirect:/comment/list";
    }
}
