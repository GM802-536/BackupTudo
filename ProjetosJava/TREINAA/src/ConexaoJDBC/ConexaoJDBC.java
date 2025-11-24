package ConexaoJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.LinkedList;
import java.util.List;
import java.sql.ResultSet;
import model.Veiculo;

public class ConexaoJDBC {

    Connection con;
    String url;
    String user;
    String password;

    public void criarConexao() {
        try {
            url = "jdbc:postgresql://localhost:5432/postgres";
            user = "postgres";
            password = "123";
            con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(true);

        } catch (SQLException ex) {

        }
    }

    public void cadastrar(Veiculo v) throws SQLException {
        criarConexao();
        PreparedStatement p = con.prepareStatement("INSERT INTO veiculo(nome, marca, cor, km, valor) VALUES (?,?,?,?,?) ");

        p.setString(1, v.nome);
        p.setString(2, v.marca);
        p.setString(3, v.cor);
        p.setDouble(4, v.km);
        p.setDouble(5, v.valor);

        con.close();
    }

    public List<Veiculo> listar(String sql) throws SQLException {
        List<Veiculo> lista = new LinkedList<>();
        criarConexao();
        Statement executaSql = con.createStatement();
        ResultSet res = executaSql.executeQuery(sql);
        con.close();

        while (res.next()) {
            String nome = res.getString("nome");
            String marca = res.getString("marca");
            String cor = res.getString("cor");
            Double km = res.getDouble("km");
            Double valor = res.getDouble("valor");
            lista.add(new Veiculo(nome, marca, cor, km, valor));
        }
        return lista;
    }
}
