package com.projeto.gestao_escolar.model;

import com.projeto.gestao_escolar.model.Enum.ModalidadeCurso;
import jakarta.persistence.*;

import java.util.Objects;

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
    private String cargaHorariaCurso;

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
                 String cargaHorariaCurso,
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
        validarTextoObrigatorio(nomeCurso, "nome do curso", 250);
    }
    private void validarDescricaoCurso(){
        validarTextoObrigatorio(descricaoCurso,"descrição do curso", 500);
    }
    private void validarCodigoCurso(){
        validarTextoObrigatorio(codigoCurso,"código do curso", 20);
    }
    private void validarCargaHorariaCurso(){
        validarInteiroObrigatorio(cargaHorariaCurso, "carga horária do curso", 10);
    }
    private void validarModalidadeCurso(){
        validarEnumObrigatorio(modalidadeCurso, "modalidade do curso");
    }
    private void validarCursoAtivo(){
        validarBooleanObrigatorio(estaAtivo,"curso está ativo?");
    }

    public void atualizarDados(Curso novoCurso){
        novoCurso.validar();
        this.nomeCurso = novoCurso.getNomeCurso();
        this.descricaoCurso = novoCurso.getDescricaoCurso();
        this.codigoCurso = novoCurso.getCodigoCurso();
        this.cargaHorariaCurso = novoCurso.getCargaHorariaCurso();
        this.modalidadeCurso = novoCurso.getModalidadeCurso();
        this.estaAtivo = novoCurso.getEstaAtivo();
        novoCurso.validar();
    }

    //GETTERS E SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public String getDescricaoCurso() {
        return descricaoCurso;
    }

    public void setDescricaoCurso(String descricaoCurso) {
        this.descricaoCurso = descricaoCurso;
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(String codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getCargaHorariaCurso() {
        return cargaHorariaCurso;
    }

    public void setCargaHorariaCurso(String cargaHorariaCurso) {
        this.cargaHorariaCurso = cargaHorariaCurso;
    }

    public ModalidadeCurso getModalidadeCurso() {
        return modalidadeCurso;
    }

    public void setModalidadeCurso(ModalidadeCurso modalidadeCurso) {
        this.modalidadeCurso = modalidadeCurso;
    }

    public boolean getEstaAtivo() {
        return estaAtivo;
    }

    public void setEstaAtivo(boolean estaAtivo) {
        this.estaAtivo = estaAtivo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Curso curso = (Curso) o;
        return estaAtivo == curso.estaAtivo && Objects.equals(id, curso.id) && Objects.equals(nomeCurso, curso.nomeCurso) && Objects.equals(descricaoCurso, curso.descricaoCurso) && Objects.equals(codigoCurso, curso.codigoCurso) && Objects.equals(cargaHorariaCurso, curso.cargaHorariaCurso) && modalidadeCurso == curso.modalidadeCurso;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomeCurso, descricaoCurso, codigoCurso, cargaHorariaCurso, modalidadeCurso, estaAtivo);
    }

    @Override
    public String toString() {
        return "Curso{" +
                "id=" + id +
                ", nomeCurso='" + nomeCurso + '\'' +
                ", descricaoCurso='" + descricaoCurso + '\'' +
                ", codigoCurso='" + codigoCurso + '\'' +
                ", cargaHorariaCurso='" + cargaHorariaCurso + '\'' +
                ", modalidadeCurso=" + modalidadeCurso +
                ", estaAtivo=" + estaAtivo +
                '}';
    }
}
