package com.Bibler.Biblis.repository;

import com.Bibler.Biblis.models.Emprestimo;
import com.Bibler.Biblis.models.StatusEmprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    @Query("SELECT e FROM Emprestimo e " +
            "JOIN FETCH e.itensEmprestimo ie " +
            "JOIN FETCH ie.livro " +
            "WHERE e.usuario.id = :usuarioId AND e.status = :status")
    List<Emprestimo> listarEmprestimosAtivosPorUsuario(
            @Param("usuarioId") Long usuarioId,
            @Param("status") StatusEmprestimo status
    );

    @Query("SELECT e FROM Emprestimo e " +
            "JOIN FETCH e.usuario u " +
            "JOIN FETCH e.itensEmprestimo ie " +
            "JOIN FETCH ie.livro " +
            "WHERE e.dataDevolucaoPrevista < :hoje AND e.status = 'ATIVO'")
    List<Emprestimo> listarEmprestimosAtrasados(@Param("hoje") LocalDate hoje);
}
