package com.yoga_project.yoga_studio.config.services;

import com.yoga_project.yoga_studio.config.DTOs.BlogCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.BlogResponseDTO;
import com.yoga_project.yoga_studio.config.DTOs.BlogUpdateDTO;
import com.yoga_project.yoga_studio.config.mappers.BlogMapper;
import com.yoga_project.yoga_studio.config.models.Blog;
import com.yoga_project.yoga_studio.config.repository.BlogRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.repository.UserRepository;


@Service
public class BlogService {

    private final BlogRepository blogRepo;
    private final UserRepository userRepo;


    public BlogService(BlogRepository blogRepo, UserRepository userRepo) {
        this.blogRepo = blogRepo;
        this.userRepo = userRepo;
    }

    //Create Blog
    public void createBlog(BlogCreateDTO dto, User admin) {
        Blog blog = new Blog();
        blog.setTitle(dto.getTitle());
        blog.setContent(dto.getContent());
        blog.setAuthor(dto.getAuthor());
        blog.setAuthorUser(admin);

        blog.setPosted(true);

        blogRepo.save(blog);
    }

    //Retrieve All
    public List<BlogResponseDTO> getAllBlogs() {
        return BlogMapper.toDTOList(
                blogRepo.findByPostedTrueOrderByCreatedAtDesc()
        );
    }

    //Pagination
    public Page<Blog> getPaginatedBlogs(Pageable pageable) {
        return blogRepo.findByPostedTrue(pageable);
    }

    //Search by Title Contents
    public List<BlogResponseDTO> searchBlogs(String searchTerm) {
        return BlogMapper.toDTOList(
                blogRepo.findByTitleContainingIgnoreCase(searchTerm)
        );
    }

    //Find by ID
    public BlogResponseDTO getBlogById(Long id) {
        Blog blog = blogRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No post found with id: " + id));

        return BlogMapper.toDTO(blog);
    }

    //Update
    public BlogResponseDTO updateBlog(Long id, BlogUpdateDTO dto) {

        Blog blog = blogRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found"));

        BlogMapper.updateEntity(blog, dto);

        Blog updated = blogRepo.save(blog);

        return BlogMapper.toDTO(updated);
    }

    //Delete
    public void deleteBlog(Long id) {
        blogRepo.deleteById(id);
    }
}
