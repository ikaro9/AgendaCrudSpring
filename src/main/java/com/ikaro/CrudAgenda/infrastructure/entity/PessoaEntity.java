package com.ikaro.CrudAgenda.infrastructure.entity;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "pessoas_db")
@Entity
public class PessoaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "Nome",nullable = false)
    private String nome;
    @Column(name = "Email",unique = true)
    private String email;
    @Column(name = "Telefone")
    private String telefone;
    @Column(name = "Endereço")
    private String endereco;
}
