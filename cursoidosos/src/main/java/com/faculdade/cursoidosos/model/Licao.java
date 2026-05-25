package com.faculdade.cursoidosos.model;

public class Licao implements Reproduzivel {

    private String titulo;
    private boolean concluida;

    public Licao(String titulo) {

        this.titulo = titulo;
    }

    @Override
    public void reproduzirAudio() {

        System.out.println("Reproduzindo áudio da lição: " + titulo);
    }

    @Override
    public void marcarConcluida() {

        concluida = true;

        System.out.println("Lição concluída!");
    }
}