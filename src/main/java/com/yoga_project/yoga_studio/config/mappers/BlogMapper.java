package com.yoga_project.yoga_studio.config.mappers;

import com.yoga_project.yoga_studio.config.DTOs.BlogCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.BlogResponseDTO;
import com.yoga_project.yoga_studio.config.DTOs.BlogUpdateDTO;
import com.yoga_project.yoga_studio.config.models.Blog;
import com.yoga_project.yoga_studio.config.models.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class BlogMapper {
    //BlogPost Entity to Response DTO
    public static BlogResponseDTO toDTO(Blog blog) {
        return BlogResponseDTO.builder()
                .id(blog.getId())
                .title(blog.getTitle())
                .content(blog.getContent())
                .author(blog.getAuthor())
                .createdAt(blog.getCreatedAt())
                .build();
    }

    //BlogPostCreateDTO to Blog Post Entity
    public static Blog toEntity(BlogCreateDTO blogPostCreateDTO, User author) {
        Blog blog = new Blog();
        blog.setTitle(blogPostCreateDTO.getTitle());
        blog.setContent(blogPostCreateDTO.getContent());
        blog.setAuthor(blogPostCreateDTO.getAuthor());
        blog.setCreatedAt(LocalDateTime.now());

        return blog;
    }

    //List Mapping
    public static List<BlogResponseDTO> toDTOList(List<Blog> blogPostsList) {
        return blogPostsList.stream()
                .map(BlogMapper::toDTO)
                .collect(Collectors.toList());
    }


    //Update existing BlogPost
    public static void updateEntity(Blog blog, BlogUpdateDTO blogPostUpdateDTO) {
        blog.setTitle(blogPostUpdateDTO.getTitle());
        blog.setContent(blogPostUpdateDTO.getContent());
        blog.setUpdatedAt(LocalDateTime.now());

    }


}
