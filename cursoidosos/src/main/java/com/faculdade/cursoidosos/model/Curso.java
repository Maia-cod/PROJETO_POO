package com.faculdade.cursoidosos.model;

import java.util.ArrayList;

public class Curso implements Acessivel {

    private int idCurso;
    private String tituloCurso;

    private ArrayList<Licao> licoes = new ArrayList<>();

    public Curso(int idCurso, String tituloCurso) {

        this.idCurso = idCurso;
        this.tituloCurso = tituloCurso;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public String getTituloCurso() {
        return tituloCurso;
    }

    public void setTituloCurso(String tituloCurso) {
        this.tituloCurso = tituloCurso;
    }

    public void adicionarLicao(Licao licao) {

        licoes.add(licao);
    }

    @Override
    public void ajustarAcessibilidade(float tamanhoFonte) {

        System.out.println("Fonte ajustada para: " + tamanhoFonte);
    }

    @Override
    public String getNivelAcessibilidade() {

        return "Modo acessível ativado";
    }

    @Override
    public String toString() {

        return "ID: " + idCurso + " | Curso: " + tituloCurso;
    }
}