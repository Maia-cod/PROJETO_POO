package com.faculdade.cursoidosos.model;

import java.util.ArrayList;

public class Instrutor extends Usuario {

    private ArrayList<Curso> cursosCriados = new ArrayList<>();

    public Instrutor(int id, String nome, String email, String senha, float fonte) {

        super(id, nome, email, senha, fonte);
    }

    public void criarCurso(Curso curso) {

        cursosCriados.add(curso);
    }

    @Override
    public void exibirMenu() {

        System.out.println("Menu do Instrutor");
    }
}