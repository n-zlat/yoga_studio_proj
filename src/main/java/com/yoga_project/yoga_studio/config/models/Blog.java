package com.yoga_project.yoga_studio.config.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;


@Entity
@Table(
        name = "blog_post",
        indexes = {
                @Index(name = "idx_blog_created_at", columnList = "created_at")
        }
)
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Size(max = 250)
    @Column(length = 250)
    private String summary;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String author;


    @Column(nullable = false)
    private boolean posted = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;


    //constructor
    public Blog() {}

    public Blog(String title, String content, String summary, String author) {
        this.title = title;
        this.content = content;
        this.summary = summary;
        this.author = author;

    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


    //g+s
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getSummary() {
        return summary;
    }
    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAuthorUser(User authorUser) {
        this.authorUser = authorUser;
    }
    public User getAuthorUser() {
        return authorUser;
    }

    public boolean isPosted() {
        return posted;
    }
    public void setPosted(boolean posted) {
        this.posted = posted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }



    //relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User authorUser;


}
