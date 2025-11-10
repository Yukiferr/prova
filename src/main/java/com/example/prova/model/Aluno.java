package com.example.prova.model;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name="Tbl_alunos")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;
    private String matricula;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne
    private Curso curso;
    public Aluno(){}
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.matricula = matricula;
    }
}
