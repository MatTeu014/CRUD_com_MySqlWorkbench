/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class CRUD {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===== CRUD ESCOLA =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarAluno(sc);
                    break;

                case 2:
                    listarAlunos();
                    break;

                case 3:
                    atualizarAluno(sc);
                    break;

                case 4:
                    excluirAluno(sc);
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    public static Connection conectar() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/escola";
        String usuario = "root";
        String senha = "senai109";

        return DriverManager.getConnection(url, usuario, senha);
    }

    public static void cadastrarAluno(Scanner sc) {
        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        String sql = "INSERT INTO alunos(nome) VALUES (?)";

        try {
            Connection conn = conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);

            stmt.executeUpdate();

            System.out.println("Aluno cadastrado com sucesso!");

            stmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno.");
            System.out.println("Mensagem: " + e.getMessage());
        }
    }

    public static void listarAlunos() {
        String sql = "SELECT * FROM alunos";

        try {
            Connection conn = conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet resultado = stmt.executeQuery();

            System.out.println("\n===== LISTA DE ALUNOS =====");

            while (resultado.next()) {
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");

                System.out.println("ID: " + id + " | Nome: " + nome);
            }

            resultado.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos.");
            System.out.println("Mensagem: " + e.getMessage());
        }
    }

    public static void atualizarAluno(Scanner sc) {
        listarAlunos();

        System.out.print("\nDigite o ID do aluno que deseja atualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o novo nome do aluno: ");
        String novoNome = sc.nextLine();

        String sql = "UPDATE alunos SET nome = ? WHERE id = ?";

        try {
            Connection conn = conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, novoNome);
            stmt.setInt(2, id);

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas > 0) {
                System.out.println("Aluno atualizado com sucesso!");
            } else {
                System.out.println("Nenhum aluno encontrado com esse ID.");
            }

            stmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno.");
            System.out.println("Mensagem: " + e.getMessage());
        }
    }

    public static void excluirAluno(Scanner sc) {
        listarAlunos();

        System.out.print("\nDigite o ID do aluno que deseja excluir: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM alunos WHERE id = ?";

        try {
            Connection conn = conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas > 0) {
                System.out.println("Aluno excluido com sucesso!");
            } else {
                System.out.println("Nenhum aluno encontrado com esse ID.");
            }

            stmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Erro ao excluir aluno.");
            System.out.println("Mensagem: " + e.getMessage());
        }
    }
}