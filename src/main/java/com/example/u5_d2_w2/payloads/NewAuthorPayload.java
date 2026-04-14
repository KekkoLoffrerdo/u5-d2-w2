package com.example.u5_d2_w2.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class NewAuthorPayload {
    private String nome;
    private String cognome;
    private String email;
    private String dataDiNascita;
}
