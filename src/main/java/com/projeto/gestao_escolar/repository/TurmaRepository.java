package com.projeto.gestao_escolar.repository;

import com.projeto.gestao_escolar.model.Aluno;
import com.projeto.gestao_escolar.model.Enum.TurnoTurma;
import com.projeto.gestao_escolar.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TurmaRepository extends JpaRepository<Turma, Long> {

    // Consultas por atributos
    List<Turma> findByNomeTurmaContainingIgnoreCase(String nome);
    List<Turma> findByTurno(TurnoTurma turno);
    List<Turma> findByAnoLetivoTurma(String anoLetivo);
    List<Turma> findBySemestreTurma(String semestre);
    List<Turma> findByIsAtivaTrue();
    List<Turma> findByIsAtivaFalse();

    // Consultas por período letivo
    List<Turma> findByAnoLetivoTurmaAndSemestreTurma(String anoLetivo, String semestre);

    // Consultas por relacionamentos
    List<Turma> findByProfessor_Id(Long professorId);

    List<Turma> findByCurso_Id(Long cursoId);

    // Consultas por alunos
    @Query("""
        SELECT t FROM Turma t
        JOIN t.alunos a
        WHERE a.id = :alunoId
    """)
    List<Turma> buscarTurmasPorAluno(@Param("alunoId") Long alunoId);

    @Query("""
        SELECT a FROM Turma t
        JOIN t.alunos a
        WHERE t.id = :turmaId
    """)
    List<Aluno> buscarAlunosPorTurma(@Param("turmaId") Long turmaId);

    // Capacidade
    @Query("""
        SELECT COUNT(a) FROM Turma t
        JOIN t.alunos a
        WHERE t.id = :turmaId
    """)
    long contarAlunosPorTurma(@Param("turmaId") Long turmaId);

    @Query("""
        SELECT t FROM Turma t
        WHERE SIZE(t.alunos) < t.capacidadeMaxima
    """)
    List<Turma> buscarTurmasComVagas();

    // Validação de duplicidade
    boolean existsByNomeTurmaIgnoreCase(String nome);

    boolean existsByNomeTurmaIgnoreCaseAndIdNot(
            String nome,
            Long id
    );
}
