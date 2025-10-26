package com.Bibler.Biblis.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Table(name = "autor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private LocalDate dataNascimento;
    private String nacionalidade;

    @Column(length = 2000)
    private String biografia;

    @ManyToMany(mappedBy = "autores")
    private List<Livro> livros;

}
