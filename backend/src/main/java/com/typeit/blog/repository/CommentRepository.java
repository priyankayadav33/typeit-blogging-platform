package com.typeit.blog.repository;

import com.typeit.blog.entity.Comment;
import com.typeit.blog.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Find all comments for a blog
    List<Comment> findByBlog(BlogPost blog);

    // Or find by blogId directly
    List<Comment> findByBlogId(Long blogId);
}
