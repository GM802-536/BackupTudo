/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexao;

import java.sql.*;
import java.util.*;
import model.Veiculo;

public class ConexaoJDBC {
    private String URL="jdbc:postgresql://localhost:5432/postgres";
    private String USER = "postgres";
    private String PASS = "123";
    
    public Connection conectar() throws SQLException{
        try{
            return  DriverManager.getConnection(URL, USER, PASS);
        }catch(SQLException e){
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }
    
    public boolean inserir(Veiculo v){
        String sql = "INSERT INTO veiculo (nome, marca, cor, km, valor) VALUES (?,?,?,?,?)";
        
        try(Connection con = conectar(); PreparedStatement stmt = con.prepareStatement(sql)){
            stmt.setString(1,v.getNome());
            stmt.setString(2,v.getMarca());
            stmt.setString(3,v.getCor());
            stmt.setDouble(4,v.getKm());
            stmt.setDouble(5,v.getValor());
            
            stmt.executeUpdate();
            return true;
        }catch(SQLException e){
            System.out.println("Erro ao inserir: " + e.getMessage());
            return false;     
        }     
    }
    
    public List<Veiculo> listar(){
        List<Veiculo> lista = new LinkedList<>();
        String sql= "SELECT * FROM veiculo";
        try(Connection con = conectar(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)){
            while (rs.next()){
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
        }catch (SQLException e){
            System.out.println("Erro ao listar: " + e.getMessage());            
        }    
        return lista;
    }
    
    public boolean deletar(int id){
        String sql = "DELETE FROM veiculo WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement stmt = con.prepareStatement(sql)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
            
        } catch(SQLException e){
            System.out.println("Erro ao deletar: " + e.getMessage());
            return false;
        }
        
    }
}
