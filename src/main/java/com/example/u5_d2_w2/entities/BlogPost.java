package com.example.u5_d2_w2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.Random;

@Getter
@Setter
@ToString
public class BlogPost {
    private long id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoDiLettura;

    public BlogPost(String categoria, String titolo, String contenuto, int tempoDiLettura) {
        Random random = new Random();
        this.id = random.nextInt(1, 10000);
        this.categoria = categoria;
        this.titolo = titolo;
        this.contenuto = contenuto;
        this.tempoDiLettura = tempoDiLettura;
        this.cover = "https://picsum.photos/200/300";
    }
}
