/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexoes;

/**
 *
 * @author User
 */

import model.Veiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {

    private final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private final String USER = "postgres";
    private final String PASS = "123";

    public Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }

    public boolean inserirVeiculo(Veiculo v) {
        String sql = "INSERT INTO veiculo (nome, marca, cor, km, valor) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getMarca());
            stmt.setString(3, v.getCor());
            stmt.setDouble(4, v.getKm());
            stmt.setDouble(5, v.getValor());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
            return false;
        }
    }

    public List<Veiculo> getTodosVeiculos() {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculo";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Veiculo v = new Veiculo(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("marca"),
                    rs.getString("cor"),
                    rs.getDouble("km"),
                    rs.getDouble("valor")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }
    
    public Veiculo getUltimoVeiculo() {
    String sql = "SELECT * FROM veiculo ORDER BY id DESC LIMIT 1";
    try (Connection conn = conectar();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        if (rs.next()) {
            return new Veiculo(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("marca"),
                rs.getString("cor"),
                rs.getDouble("km"),
                rs.getDouble("valor")
            );
        }
    } catch (SQLException e) {
        System.out.println("Erro ao buscar último veículo: " + e.getMessage());
    }
    return null;
    }
    
}

