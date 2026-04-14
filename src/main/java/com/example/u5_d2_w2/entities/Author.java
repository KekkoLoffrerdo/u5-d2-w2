package com.example.u5_d2_w2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.Random;

@Getter
@Setter
@ToString
public class Author {
    private long id;
    private String nome;
    private String cognome;
    private String email;
    private String dataDiNascita;
    private String avatar;

    public Author(String nome, String cognome, String email, String dataDiNascita) {
        Random random = new Random();
        this.id = random.nextInt(1, 10000);
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataDiNascita = dataDiNascita;
        this.avatar = "https://ui-avatars.com/api/?name=" + nome + "+" + cognome;
    }
}
