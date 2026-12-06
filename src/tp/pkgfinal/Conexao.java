/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkgfinal;
import java.sql.*;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author cavia
 */
public class Conexao {
    
    private static final String URL =
       "jdbc:sqlserver://127.0.0.1:1433;databaseName=master;"
    + "integratedSecurity=true;encrypt=false;trustServerCertificate=true;";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL);
    }
    
    public static void inserirAluno(Aluno aluno) {

    String sql = "INSERT INTO Aluno (nome, idade, peso, altura, objetivo) "
               + "VALUES (?, ?, ?, ?, ?)";

    try (Connection con = getConexao();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, aluno.getNome());
        stmt.setInt(2, aluno.getIdade());
        stmt.setFloat(3, aluno.getPeso());
        stmt.setFloat(4, aluno.getAltura());
        stmt.setString(5, aluno.getObjetivo());

        stmt.executeUpdate();

        System.out.println("Aluno cadastrado com sucesso!");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            null,
            "Erro ao cadastrar aluno: " + e.getMessage()
        );
    }
}

    public static void main(String[] args) {
        try (Connection con = getConexao()) {
            System.out.println("Conexao OK");

            DatabaseMetaData db = con.getMetaData();

            System.out.println("Driver: " + db.getDriverName());
            System.out.println("Usuario: " + db.getUserName());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
