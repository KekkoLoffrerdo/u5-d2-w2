package com.example.u5_d2_w2.controllers;

import com.example.u5_d2_w2.entities.BlogPost;
import com.example.u5_d2_w2.payloads.NewBlogPostPayload;
import com.example.u5_d2_w2.services.BlogPostsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostsController {

    private final BlogPostsService blogPostsService;

    public BlogPostsController(BlogPostsService blogPostsService) {
        this.blogPostsService = blogPostsService;
    }

    @GetMapping
    public List<BlogPost> findAll() {
        return this.blogPostsService.findAll();
    }

    @GetMapping("/{blogPostId}")
    public BlogPost findById(@PathVariable long blogPostId) {
        return this.blogPostsService.findById(blogPostId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost createBlogPost(@RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.saveBlogPost(body);
    }

    @PutMapping("/{blogPostId}")
    public BlogPost findByIdAndUpdate(@PathVariable long blogPostId, @RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.findByIdAndUpdate(blogPostId, body);
    }

    @DeleteMapping("/{blogPostId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable long blogPostId) {
        this.blogPostsService.findByIdAndDelete(blogPostId);
    }
}
