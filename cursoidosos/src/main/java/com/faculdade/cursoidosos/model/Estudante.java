package com.faculdade.cursoidosos.model;

import java.util.ArrayList;

public class Estudante extends Usuario {

    private ArrayList<Curso> cursosMatriculados = new ArrayList<>();

    public Estudante(int id, String nome, String email, String senha, float fonte) {

        super(id, nome, email, senha, fonte);
    }

    public void matricularCurso(Curso curso) {

        cursosMatriculados.add(curso);
    }

    @Override
    public void exibirMenu() {

        System.out.println("Menu do Estudante");
    }
}