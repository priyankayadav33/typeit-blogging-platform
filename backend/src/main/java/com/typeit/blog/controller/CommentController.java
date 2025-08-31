package com.typeit.blog.controller;

import com.typeit.blog.entity.Comment;
import com.typeit.blog.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // ✅ Add a comment to a blog
    @PostMapping("/blog/{blogId}")
    public ResponseEntity<Comment> addComment(@PathVariable Long blogId, @RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.addComment(blogId, comment));
    }

    // ✅ Get all comments for a blog
    @GetMapping("/blog/{blogId}")
    public ResponseEntity<List<Comment>> getCommentsByBlog(@PathVariable Long blogId) {
        return ResponseEntity.ok(commentService.getCommentsByBlog(blogId));
    }

    // ✅ Get comment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.getCommentById(id));
    }

    // ✅ Update a comment
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.updateComment(id, comment));
    }

    // ✅ Delete a comment
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteComment(@PathVariable Long id) {
    commentService.deleteComment(id);
    return ResponseEntity.ok("Comment deleted successfully");
}
}
