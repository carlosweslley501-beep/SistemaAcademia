package br.edu.poo.m0032.model;

import java.time.LocalDate;

public class AvaliacaoFisica {

    private Long id;
    private double peso;
    private double altura;
    private double imc;
    private LocalDate dataAvaliacao;
    private String observacoes;
    private Aluno aluno;

    public AvaliacaoFisica(Long id, double peso, double altura, double imc,
                           LocalDate dataAvaliacao, String observacoes, Aluno aluno) {
        this.id = id;
        this.peso = peso;
        this.altura = altura;
        this.imc = imc;
        this.dataAvaliacao = dataAvaliacao;
        this.observacoes = observacoes;
        this.aluno = aluno;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public LocalDate getDataAvaliacao() {
        return dataAvaliacao;
    }

    public void setDataAvaliacao(LocalDate dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}
