package com.projeto.gestao_escolar.repository;

import com.projeto.gestao_escolar.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Buscas pessoais
    List<Aluno> findByNomeAlunoContainingIgnoreCase(String nome);
    Optional<Aluno> findByCpfAluno(String cpf);
    Optional<Aluno> findByEmailAlunoIgnoreCase(String email);
    Optional<Aluno> findByRgAluno(String rg);

    List<Aluno> findByNomeMaeAlunoContainingIgnoreCase(String nomeMae);

    // Buscas por localização
    List<Aluno> findByCidadeAlunoIgnoreCase(String cidade);

    List<Aluno> findByEstadoAlunoIgnoreCase(String estado);
    List<Aluno> findByUfAlunoIgnoreCase(String uf);
    List<Aluno> findByBairroAlunoContainingIgnoreCase(String bairro);

    // Buscas por nascimento
    List<Aluno> findByDataDeNascimentoAlunoBetween(Date inicio, Date fim);

    // Buscas por turma
    @Query("""
        SELECT a FROM Aluno a
        JOIN a.turmas t
        WHERE t.id = :turmaId
    """)
    List<Aluno> buscarAlunosPorTurma(@Param("turmaId") Long turmaId);

    @Query("""
        SELECT a FROM Aluno a
        WHERE SIZE(a.turmas) > 0
    """)
    List<Aluno> buscarAlunosMatriculados();

    @Query("""
        SELECT a FROM Aluno a
        WHERE SIZE(a.turmas) = 0
    """)
    List<Aluno> buscarAlunosSemTurma();

    // Validações de duplicidade
    boolean existsByCpfAluno(String cpf);
    boolean existsByEmailAlunoIgnoreCase(String email);
    boolean existsByCpfAlunoAndIdNot(String cpf, Long id);
    boolean existsByEmailAlunoIgnoreCaseAndIdNot(String email, Long id);
}
