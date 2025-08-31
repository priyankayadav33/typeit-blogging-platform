package com.typeit.blog.controller;

import com.typeit.blog.entity.BlogPost;
import com.typeit.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    private BlogService blogService;

    // ✅ Create a new blog
    @PostMapping
    public ResponseEntity<BlogPost> createBlog(@RequestBody BlogPost blog) {
        BlogPost savedBlog = blogService.createBlog(blog);
        return ResponseEntity.ok(savedBlog);
    }

    // ✅ Get all blogs
    @GetMapping
    public ResponseEntity<List<BlogPost>> getAllBlogs() {
        return ResponseEntity.ok(blogService.getAllBlogs());
    }

    // ✅ Get blog by id
    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getBlogById(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.getBlogById(id));
    }

    // ✅ Update blog
    @PutMapping("/{id}")
    public ResponseEntity<BlogPost> updateBlog(@PathVariable Long id, @RequestBody BlogPost blog) {
        return ResponseEntity.ok(blogService.updateBlog(id, blog));
    }

    // ✅ Delete blog
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
        return ResponseEntity.ok("Blog deleted successfully!");
    }
}
