/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhobd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author guimelo
 */
public class DAO {
    //Classe com método para manipular dados no banco

    private Connection con; //guardo infos da conexao com o banco
    private ResultSet res; // guarda lista de registro consultados
    private Statement stm; //guarda infos da instancia 
    private String usuario = "root";
    private String senha = "mysql";
    private String driver = "com.mysql.cj.jdbc.Driver";
    private String url = "jdbc:mysql://localhost:3306/trabalhobd";

    public void conectar() {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, usuario, senha);
            JOptionPane.showMessageDialog(null, "Conexao realizada com sucesso!");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, " Classe nao encontrada");
            System.out.println("Erro:" + ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco!");
            System.out.println("Erro:" + ex);

        }

    }

    public ResultSet consultar(String comando) {
        try {
            //Instancia de comunicação com o camdno
            stm = con.createStatement();

            //Executar o comando
            res = stm.executeQuery(comando);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar o banco!");
            System.out.println("Erro:" + ex);
        }
        //Retornar os registros encontrados
        return res;

    }

    public boolean excluir(String comando) {

        try {
            stm = con.createStatement();
            stm.executeUpdate(comando);
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir o registro!\n" + ex.getMessage());
            System.out.println("Erro:" + ex);
            return false;
        }

    }

    public boolean inserir(String comando) {

        try {
            stm = con.createStatement();
            stm.executeUpdate(comando);
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir o registro!\n" + ex.getMessage());
            System.out.println("Erro:" + ex);
            return false;
        }

    }
    
    public boolean atualizar(String comando) {
        try {
            stm = con.createStatement();
            stm.executeUpdate(comando);
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar o registro!\n" + ex.getMessage());
            System.out.println("Erro:" + ex);
            return false;
        }
    }

}
