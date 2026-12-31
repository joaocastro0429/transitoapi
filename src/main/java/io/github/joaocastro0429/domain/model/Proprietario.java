package io.github.joaocastro0429.domain.model;


import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "tb_proprietario")
public class Proprietario {
    private  Long id;
    private String nome;
    private String email;
    private String telefone;

    }
