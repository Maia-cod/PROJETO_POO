package com.faculdade.seniorcursos.database;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        if (conn != null) {

            System.out.println("Banco conectado!");

            Conexao.fechar(conn);

        } else {

            System.out.println("Falha na conexao.");

        }
    }
}