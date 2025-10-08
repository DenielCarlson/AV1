package com.facul.AV1.model;

import com.facul.AV1.model.Departamento;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Funcionario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nome;


    private String email;


    private LocalDate dataAdmissao;


    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;
}
