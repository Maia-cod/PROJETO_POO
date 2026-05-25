package com.faculdade.cursoidosos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Scanner;

import com.faculdade.cursoidosos.model.Curso;
@SpringBootApplication
public class CursoidososApplication {
	static Scanner scanner = new Scanner(System.in);

    static ArrayList<Curso> cursos = new ArrayList<>();

	public static void main(String[] args) {
		SpringApplication.run(CursoidososApplication.class, args);

        int opcao;

        do {

            System.out.println("\n===== SENIORCURSOS =====");

            System.out.println("1 - Cadastrar Curso");
            System.out.println("2 - Listar Cursos");
            System.out.println("3 - Buscar Curso");
            System.out.println("4 - Atualizar Curso");
            System.out.println("5 - Remover Curso");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarCurso();
                    break;

                case 2:
                    listarCursos();
                    break;

                case 3:
                    buscarCurso();
                    break;

                case 4:
                    atualizarCurso();
                    break;

                case 5:
                    removerCurso();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    public static void cadastrarCurso() {

        System.out.print("ID do curso: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome do curso: ");
        String nome = scanner.nextLine();

        Curso curso = new Curso(id, nome);

        cursos.add(curso);

        System.out.println("Curso cadastrado com sucesso!");
    }

    public static void listarCursos() {

        if (cursos.isEmpty()) {

            System.out.println("Nenhum curso cadastrado.");

        } else {

            for (Curso curso : cursos) {

                System.out.println(curso);
            }
        }
    }

    public static void buscarCurso() {

        System.out.print("Digite o ID do curso: ");

        int id = scanner.nextInt();

        for (Curso curso : cursos) {

            if (curso.getIdCurso() == id) {

                System.out.println(curso);

                return;
            }
        }

        System.out.println("Curso não encontrado.");
    }

    public static void atualizarCurso() {

        System.out.print("Digite o ID do curso: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        for (Curso curso : cursos) {

            if (curso.getIdCurso() == id) {

                System.out.print("Novo nome do curso: ");

                String novoNome = scanner.nextLine();

                curso.setTituloCurso(novoNome);

                System.out.println("Curso atualizado.");

                return;
            }
        }

        System.out.println("Curso não encontrado.");
    }

    public static void removerCurso() {

        System.out.print("Digite o ID do curso: ");

        int id = scanner.nextInt();

        for (Curso curso : cursos) {

            if (curso.getIdCurso() == id) {

                cursos.remove(curso);

                System.out.println("Curso removido.");

                return;
            }
        }

        System.out.println("Curso não encontrado.");
    }
}
