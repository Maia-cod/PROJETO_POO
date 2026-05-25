package com.faculdade.seniorcursos.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    // Nome do banco criado
    private static final String URL =
            "jdbc:mysql://localhost:3306/seniorcursos";

    // Usuario do mysql
    private static final String USER = "root";

    // Senha do mysql
    private static final String PASSWORD = "123456";

    public static Connection conectar() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexao realizada com sucesso!");

        } catch (ClassNotFoundException e) {

            System.out.println("Driver do MySQL nao encontrado!");

        } catch (SQLException e) {

            System.out.println("Erro ao conectar no banco!");
            System.out.println(e.getMessage());

        }

        return conn;
    }

    public static void fechar(Connection conn) {

        try {

            if (conn != null) {
                conn.close();
                System.out.println("Conexao encerrada.");
            }

        } catch (SQLException e) {

            System.out.println("Erro ao fechar conexao.");

        }
    }
}