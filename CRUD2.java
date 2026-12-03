/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.Scanner;

public class CRUD2 {

    public static Connection conexao() throws SQLException{
        
        String url = "jdbc:mysql://127.0.0.1:3306/escola";
        String usuario = "root";
        String senha = "senai109";
        
        return DriverManager.getConnection(url, usuario, senha);
        
    }
    
    public static void cadastrarCliente(){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o nome do aluno:");
        String nome = sc.nextLine();
        
        String sql = "INSERT INTO cliente(nome_cliente) VALUES(?)";
        
        try{
            
            
            
        }catch(){
            
            
            
        }
        
    }
    
    public static void cadastrarPet(){


        
    }
    

    
}
