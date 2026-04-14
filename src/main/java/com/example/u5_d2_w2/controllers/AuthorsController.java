package com.example.u5_d2_w2.controllers;

import com.example.u5_d2_w2.entities.Author;
import com.example.u5_d2_w2.payloads.NewAuthorPayload;
import com.example.u5_d2_w2.services.AuthorsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorsController {

    private final AuthorsService authorsService;

    public AuthorsController(AuthorsService authorsService) {
        this.authorsService = authorsService;
    }

    @GetMapping
    public List<Author> findAll() {
        return this.authorsService.findAll();
    }

    @GetMapping("/{authorId}")
    public Author findById(@PathVariable long authorId) {
        return this.authorsService.findById(authorId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author createAuthor(@RequestBody NewAuthorPayload body) {
        return this.authorsService.saveAuthor(body);
    }

    @PutMapping("/{authorId}")
    public Author findByIdAndUpdate(@PathVariable long authorId, @RequestBody NewAuthorPayload body) {
        return this.authorsService.findByIdAndUpdate(authorId, body);
    }

    @DeleteMapping("/{authorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable long authorId) {
        this.authorsService.findByIdAndDelete(authorId);
    }
}