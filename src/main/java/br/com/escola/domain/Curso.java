package br.com.escola.domain;

import java.io.Serializable;

import br.com.escola.enums.Modalidade;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Curso implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer cargaHoraria;
    private Modalidade modalidade;

    public Curso() {
    }

    public Curso(Long id, String nome, Integer cargaHoraria, Modalidade modalidade) {
        this.id = id;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.modalidade = modalidade;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public Long getId() {
        return id;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public String getNome() {
        return nome;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setModalidade(Modalidade modalidade) {
        this.modalidade = modalidade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
