// Sistema de Cadastro - Exemplo em Java
// Feito para atividade acadêmica

import java.util.ArrayList;
import java.util.Scanner;

// Classe Aluno
class Aluno {
    String nome;
    int idade;

    Aluno(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade;
    }
}

// Classe Curso
class Curso {
    String nome;
    int cargaHoraria;

    Curso(String nome, int cargaHoraria) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    public String toString() {
        return "Curso: " + nome + " | Carga Horária: " + cargaHoraria + "h";
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Aluno> alunos = new ArrayList<>();
        ArrayList<Curso> cursos = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== Sistema de Cadastro ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Listar Alunos");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Listar Cursos");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do aluno: ");
                    String nomeAluno = scanner.nextLine();
                    System.out.print("Idade do aluno: ");
                    int idade = scanner.nextInt();
                    alunos.add(new Aluno(nomeAluno, idade));
                    System.out.println("Aluno cadastrado!");
                    break;
                case 2:
                    System.out.println("\n--- Lista de Alunos ---");
                    for (Aluno a : alunos) {
                        System.out.println(a);
                    }
                    break;
                case 3:
                    System.out.print("Nome do curso: ");
                    String nomeCurso = scanner.nextLine();
                    System.out.print("Carga horária: ");
                    int carga = scanner.nextInt();
                    cursos.add(new Curso(nomeCurso, carga));
                    System.out.println("Curso cadastrado!");
                    break;
                case 4:
                    System.out.println("\n--- Lista de Cursos ---");
                    for (Curso c : cursos) {
                        System.out.println(c);
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
              }
