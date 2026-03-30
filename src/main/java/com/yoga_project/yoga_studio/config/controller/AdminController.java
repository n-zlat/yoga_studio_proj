//package controller;
//
//import models.Blog;
//import models.YogaClass;
//import services.YogaClassService;
//import services.BlogService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//
//import jakarta.validation.Valid;
//import org.springframework.validation.BindingResult;
//
//
//@Controller
//@RequestMapping("/admin")
//public class AdminController {
//    @Autowired
//    private YogaClassService yogaClassService;
//
//    @Autowired
//    private BlogService blogService;
//
//    //dash
//    @GetMapping
//    public String dashboard() {
//        return "admin/dashboard";
//
//    }
//
//    //yoga classes
//    @GetMapping("/admin/classes")
//    public String manageClasses(Model model) {
//        model.addAttribute("classes", yogaClassService.getUpcomingClasses());
//        model.addAttribute("newClass", new YogaClass());
//
//        return "admin/classes";
//
//    }
//
//    @GetMapping("/admin/classes")
//    public String createClass(@Valid @ModelAttribute ("newClass") YogaClass yogaClass, BindingResult result, Model model) {
//        if (result.hasErrors()) {
//            model.addAttribute("classes", yogaClassService.getUpcomingClasses());
//            return "admin/classes";
//        }
//
//        yogaClassService.createClass(yogaClass);
//
//        return "redirect:/admin/classes";
//
//    }
//
//    @GetMapping("/admin/classes/delete/{classId}")
//    public String deleteClass (@PathVariable Long classId) {
//        yogaClassService.deleteClass(classId);
//
//        return "redirect:/admin/classes";
//
//    }
//
//    //blog posts
//    @GetMapping("/admin/blog")
//    public String manageBlog(Model model) {
//        model.addAttribute("posts", blogService.getAllBlogs());
//        model.addAttribute("newPost", new Blog());
//
//        return "admin/blog";
//
//    }
//
//    @PostMapping("/admin/blog")
//    public String createBlog(@Valid @ModelAttribute("newPost") Blog blog, BindingResult result, Model model) {
//        if (result.hasErrors()) {
//            model.addAttribute("posts", blogService.getAllBlogs());
//            return "admin/blog";
//        }
//
//        blogService.createBlog(blog);
//
//        return "redirect:/admin/blog";
//
//    }
//
//    @GetMapping("/admin/blog/delete/{postId}")
//    public String deleteBlog(@PathVariable Long postId) {
//        blogService.deleteBlog(postId);
//
//        return "redirect:/admin/blog";
//
//    }
//
//
//}

package com.yoga_project.yoga_studio.config.controller;

import com.yoga_project.yoga_studio.config.DTOs.BlogCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.YogaClassCreateDTO;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.services.BlogService;
import com.yoga_project.yoga_studio.config.services.UserService;
import com.yoga_project.yoga_studio.config.services.YogaClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.beans.PropertyEditorSupport;
import java.security.Principal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final YogaClassService yogaClassService;
    private final BlogService blogService;
    private final UserService userService;

    //Admin Dashboard
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("classCount", yogaClassService.getAllClasses().size());
        model.addAttribute("blogCount", blogService.getAllBlogs().size());
        return "admin/dashboard";
    }

    //Admin Management Classes
    @GetMapping("/classes")
    public String manageClasses(Model model) {
        model.addAttribute("classes", yogaClassService.getUpcomingClasses());
        model.addAttribute("newClass", new YogaClassCreateDTO());
        return "admin/classes";
    }

    @PostMapping("/classes")
    public String createClass(@Valid @ModelAttribute("newClass") YogaClassCreateDTO dto,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            model.addAttribute("classes", yogaClassService.getUpcomingClasses());
            return "admin/classes";
        }

        yogaClassService.createClass(dto);

        return "redirect:/admin/classes?success=Class+Created";
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        binder.registerCustomEditor(LocalDateTime.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(LocalDateTime.parse(text, formatter));
            }
        });
    }

    //Admin Management Blog
    @GetMapping("/blog")
    public String manageBlog(Model model) {
        model.addAttribute("posts", blogService.getAllBlogs());
        model.addAttribute("newPost", new BlogCreateDTO());
        return "admin/blog";
    }

    @PostMapping("/blog")
    public String createBlog(@Valid @ModelAttribute("newPost") BlogCreateDTO dto,
                             BindingResult result,
                             Model model,
                             Principal principal) {
        if (result.hasErrors()) {
            model.addAttribute("posts", blogService.getAllBlogs());
            return "admin/blog";
        }
        User admin = userService.findByUsername(principal.getName());
        blogService.createBlog(dto, admin);
        return "redirect:/admin/blog?success=Post Created";
    }

    @PostMapping("/blog/delete/{postId}")
    public String deleteBlog(@PathVariable Long postId) {
        blogService.deleteBlog(postId);
        return "redirect:/admin/blog";
    }

    @PostMapping("/classes/delete/{classId}")
    public String deleteClass(@PathVariable Long classId) {
        yogaClassService.deleteClass(classId);
        return "redirect:/admin/classes";
    }
}


