package com.yoga_project.yoga_studio.config.controller;

import com.yoga_project.yoga_studio.config.DTOs.BlogCreateDTO;
import com.yoga_project.yoga_studio.config.models.Blog;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.services.BlogService;
import com.yoga_project.yoga_studio.config.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@Controller
@RequestMapping("/blog")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService blogService;
    private final UserService userService;

    //All Blog Posts
    @GetMapping
    public String showBlogList(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by("createdAt").descending());

        Page<Blog> blogPage = blogService.getPaginatedBlogs(pageable);

        model.addAttribute("blogPage", blogPage);
        model.addAttribute("currentPage", page);
        return "blog";
    }

    // Show Blog Post
    @GetMapping("/{id}")
    public String showBlogPost(@PathVariable Long id, Model model) {
        model.addAttribute("post", blogService.getBlogById(id));
        return "blog-post";
    }

    // Create Blog Post
    @PostMapping("/new")
    public String createPost(@ModelAttribute("post") BlogCreateDTO dto, Principal principal) {
        User admin = userService.findByUsername(principal.getName());
        blogService.createBlog(dto, admin);
        return "redirect:/blog?success=Post published!";
    }
}