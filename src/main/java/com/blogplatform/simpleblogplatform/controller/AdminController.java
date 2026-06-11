package com.blogplatform.simpleblogplatform.controller;

import com.blogplatform.simpleblogplatform.exception.ResourceNotFoundException;
import com.blogplatform.simpleblogplatform.model.Post;
import com.blogplatform.simpleblogplatform.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final PostService postService;
    public AdminController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public String showPostListDashboard(Model model, Pageable pageable){
        Page<Post> allPosts = postService.findAll(pageable);
        model.addAttribute("posts", allPosts);
        return "admin/list-posts";
    }

    @GetMapping("/posts/new")
    public String showNewPostForm(Model model){
        Post post = new Post();
        model.addAttribute("post", post);
        return "admin/post-form";
    }

    @PostMapping("/posts")
    public String savePost(@Valid @ModelAttribute("posts") Post post, BindingResult bindingResult, Principal principal){
        String username = principal.getName();
        postService.savePost(post,username);
        if(bindingResult.hasErrors()){
            return "admin/post-form";
        }
        return "redirect:/admin/posts";
    }

    @GetMapping("/posts/edit/{id}")
    public String showEditPostForm(@PathVariable Long id, Model model){
        Post post = postService.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found with ID: "+ id));
        model.addAttribute("post", post);
        return "admin/post-form";
    }

    @PostMapping("/posts/delete/{id}")
    public String deletePost(@PathVariable Long id){
        postService.delete(id);
        return "redirect:/admin/posts";
    }
}
