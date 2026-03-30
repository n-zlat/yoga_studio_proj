package com.yoga_project.yoga_studio.config.repository;

import com.yoga_project.yoga_studio.config.models.Blog;

//import com.yoga_project.yoga_studio.config.models.User;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog,Long> {
    List<Blog> findByPostedTrueOrderByCreatedAtDesc();
    List<Blog> findByTitleContainingIgnoreCase(String searchTerm);
    @Override
    @NonNull
    Page<Blog> findAll(@NonNull Pageable pageable);
    Page<Blog> findByPostedTrue(Pageable pageable);

}
