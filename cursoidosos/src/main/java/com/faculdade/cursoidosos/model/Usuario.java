package com.faculdade.cursoidosos.model;

public abstract class Usuario implements Acessivel {

    private int idUsuario;
    private String nome;
    private String email;
    private String senha;
    private float tamanhoFontePref;

    public Usuario(int idUsuario, String nome, String email, String senha, float tamanhoFontePref) {

        this.idUsuario = idUsuario;
        setNome(nome);
        setEmail(email);
        this.senha = senha;
        setTamanhoFontePref(tamanhoFontePref);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (!nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email.contains("@")) {
            this.email = email;
        }
    }

    public float getTamanhoFontePref() {
        return tamanhoFontePref;
    }

    public void setTamanhoFontePref(float tamanhoFontePref) {

        if (tamanhoFontePref >= 14 && tamanhoFontePref <= 32) {
            this.tamanhoFontePref = tamanhoFontePref;
        }
    }

    public boolean fazerLogin(String email, String senha) {

        return this.email.equals(email) && this.senha.equals(senha);
    }

    @Override
    public void ajustarAcessibilidade(float tamanhoFonte) {

        setTamanhoFontePref(tamanhoFonte);
    }

    @Override
    public String getNivelAcessibilidade() {

        return "Fonte atual: " + tamanhoFontePref;
    }

    public abstract void exibirMenu();
}