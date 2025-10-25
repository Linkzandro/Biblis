package com.Bibler.Biblis.repository;

import com.Bibler.Biblis.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByQuantidadeDisponivelGreaterThanOrderByTitulo(Integer quantidade);

    @Query("SELECT l FROM Livro l WHERE LOWER(l.categoria.nome) = LOWER(:categoriaNome)")
    List<Livro> buscarPorCategoria(@Param("categoriaNome") String categoriaNome);

    @Query("SELECT l FROM Livro l JOIN l.autores a WHERE LOWER(a.nome) = LOWER(:autorNome) ORDER BY l.anoPublicacao")
    List<Livro> buscarPorAutor(@Param("autorNome") String autorNome);

    @Query("SELECT l.categoria.nome, COUNT(l) FROM Livro l GROUP BY l.categoria.nome ORDER BY COUNT(l) DESC")
    List<Object[]> contarLivrosPorCategoria();
}
