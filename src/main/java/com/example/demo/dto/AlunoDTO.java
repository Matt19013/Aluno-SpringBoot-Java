package com.example.demo.dto;

import com.example.demo.entity.Endereco;

public class AlunoDTO {

    private Long id;
    private String nome;
    private String email;

    private Endereco Endereco;

    public AlunoDTO() {
    }

    public AlunoDTO(Long id, String nome, String email, Endereco endereco ) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.Endereco = endereco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() { return Endereco; }

    public void setEndereco(Endereco endereco) { Endereco = endereco; }
}

