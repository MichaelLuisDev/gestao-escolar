package com.projeto.gestao_escolar.model;

import com.projeto.gestao_escolar.model.Enum.ModalidadeCurso;
import jakarta.persistence.*;
import static com.projeto.gestao_escolar.utils.ValidacaoUtils.*;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_da_turma", nullable = false)
    private String nomeCurso;

    @Column(name = "descricao", nullable = false)
    private String descricaoCurso;

    @Column(name = "codigo", nullable = false, unique = true)
    private String codigoCurso;

    @Column(name = "carga_horaria", nullable = false)
    private Long cargaHorariaCurso;

    @Column(name = "modalidade", nullable = false)
    private ModalidadeCurso modalidadeCurso;

    @Column(name = "ativo", nullable = false)
    private boolean estaAtivo;

    public Curso() {
    }

    public Curso(Long id,
                 String nomeCurso,
                 String descricaoCurso,
                 String codigoCurso,
                 Long cargaHorariaCurso,
                 ModalidadeCurso modalidadeCurso,
                 boolean estaAtivo) {

        this.id = id;
        this.nomeCurso = nomeCurso;
        this.descricaoCurso = descricaoCurso;
        this.codigoCurso = codigoCurso;
        this.cargaHorariaCurso = cargaHorariaCurso;
        this.modalidadeCurso = modalidadeCurso;
        this.estaAtivo = estaAtivo;
    }

    //Métodos de validação
    public void validar(){
        validarNomeCurso();
        validarDescricaoCurso();
        validarCodigoCurso();
        validarCargaHorariaCurso();
        validarModalidadeCurso();
        validarCursoAtivo();
    }

    private void validarNomeCurso(){
        validarInteiroObrigatorio(nomeCurso, "nome do curso", 50);
    }
}
