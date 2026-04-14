package com.example.u5_d2_w2.services;

import com.example.u5_d2_w2.entities.BlogPost;
import com.example.u5_d2_w2.exceptions.NotFoundException;
import com.example.u5_d2_w2.payloads.NewBlogPostPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class BlogPostsService {
    private final List<BlogPost> blogPostsDB = new ArrayList<>();

    public List<BlogPost> findAll() {
        return this.blogPostsDB;
    }

    public BlogPost saveBlogPost(NewBlogPostPayload body) {
        BlogPost newBlogPost = new BlogPost(
                body.getCategoria(),
                body.getTitolo(),
                body.getContenuto(),
                body.getTempoDiLettura()
        );

        this.blogPostsDB.add(newBlogPost);
        log.info("Il blog post con id " + newBlogPost.getId() + " è stato creato correttamente!");
        return newBlogPost;
    }

    public BlogPost findById(long blogPostId) {
        BlogPost found = null;

        for (BlogPost blogPost : this.blogPostsDB) {
            if (blogPost.getId() == blogPostId) {
                found = blogPost;
            }
        }

        if (found == null) throw new NotFoundException(blogPostId);
        return found;
    }

    public BlogPost findByIdAndUpdate(long blogPostId, NewBlogPostPayload body) {
        BlogPost found = null;

        for (BlogPost blogPost : this.blogPostsDB) {
            if (blogPost.getId() == blogPostId) {
                found = blogPost;
                found.setCategoria(body.getCategoria());
                found.setTitolo(body.getTitolo());
                found.setContenuto(body.getContenuto());
                found.setTempoDiLettura(body.getTempoDiLettura());
                found.setCover("https://picsum.photos/200/300");
            }
        }

        if (found == null) throw new NotFoundException(blogPostId);
        return found;
    }

    public void findByIdAndDelete(long blogPostId) {
        BlogPost found = null;

        for (BlogPost blogPost : this.blogPostsDB) {
            if (blogPost.getId() == blogPostId) {
                found = blogPost;
            }
        }

        if (found == null) throw new NotFoundException(blogPostId);

        this.blogPostsDB.remove(found);
    }
}
