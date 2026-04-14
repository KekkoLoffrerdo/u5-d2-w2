package com.example.u5_d2_w2.services;

import com.example.u5_d2_w2.entities.Author;
import com.example.u5_d2_w2.exceptions.NotFoundException;
import com.example.u5_d2_w2.payloads.NewAuthorPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class AuthorsService {
    private final List<Author> authorsDB = new ArrayList<>();

    public List<Author> findAll() {
        return this.authorsDB;
    }

    public Author saveAuthor(NewAuthorPayload body) {
        Author newAuthor = new Author(
                body.getNome(),
                body.getCognome(),
                body.getEmail(),
                body.getDataDiNascita()
        );

        this.authorsDB.add(newAuthor);
        log.info("L'autore con id " + newAuthor.getId() + " è stato creato correttamente!");
        return newAuthor;
    }

    public Author findById(long authorId) {
        Author found = null;

        for (Author author : this.authorsDB) {
            if (author.getId() == authorId) {
                found = author;
            }
        }

        if (found == null) throw new NotFoundException(authorId);
        return found;
    }

    public Author findByIdAndUpdate(long authorId, NewAuthorPayload body) {
        Author found = null;

        for (Author author : this.authorsDB) {
            if (author.getId() == authorId) {
                found = author;
                found.setNome(body.getNome());
                found.setCognome(body.getCognome());
                found.setEmail(body.getEmail());
                found.setDataDiNascita(body.getDataDiNascita());
                found.setAvatar("https://ui-avatars.com/api/?name=" + body.getNome() + "+" + body.getCognome());
            }
        }

        if (found == null) throw new NotFoundException(authorId);
        return found;
    }

    public void findByIdAndDelete(long authorId) {
        Author found = null;

        for (Author author : this.authorsDB) {
            if (author.getId() == authorId) {
                found = author;
            }
        }

        if (found == null) throw new NotFoundException(authorId);

        this.authorsDB.remove(found);
    }
}
