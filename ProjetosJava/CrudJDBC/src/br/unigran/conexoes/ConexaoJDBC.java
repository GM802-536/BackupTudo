package br.unigran.conexoes;

import br.unigran.models.Produto;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
create table produto(
id serial primary key not null,
nome varchar(50),
descricao text,
valor numeric(5,3)
) 

*/

public class ConexaoJDBC {
    Connection con;
    String url;
    String user;
    String password;


    // Método responsável por criar uma conexão com o banco de dados
    public void criarConexao(){
        try {
            url = "jdbc:postgresql://0.0.0.0:5432/postgres"; // caminho do banco
            user = "postgres";
            password = "1234";
            
            con = DriverManager.getConnection(url, user, password);
           // con.setAutoCommit(true);
            
        } catch (SQLException ex) {
            Logger.getLogger(ConexaoJDBC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    // Método para inserir um novo produto no banco de dados
    public void salvar(Produto prod) throws SQLException{
        criarConexao();
        String sql;
        int posicao=1;
        if(prod.getId()>0){
           sql="update public.Produto set nome =?,valor=?,descricao=?  where id=?";  
        }else
            sql="INSERT INTO public.produto(nome, valor, descricao) VALUES(?,?,?)";
        // Utilização de PreparedStatement para evitar SQL Injection
        PreparedStatement p = con.prepareStatement(sql);

        // Possível erro: os índices do PreparedStatement começam em 1, não 0
        
        if(prod.getId()>0)
            p.setInt(posicao++, prod.getId());
        p.setString(posicao++, prod.getNome());
        p.setDouble(posicao++, prod.getValor());
        p.setString(posicao++, prod.getDescricao());
        
        p.executeUpdate();  
        con.close(); // Fecha a conexão
    }

    // Método para deletar registros com base em um comando SQL
    public void delete(int id) throws SQLException{
        criarConexao();
        Statement excutaSql = con.createStatement();
        excutaSql.executeUpdate("delete from public.produto where id="+id); 
        excutaSql.close();
        con.close();
    }

    // Método para realizar consultas no banco de dados
    public List<Produto> consulta(String tabela) throws SQLException{
        List<Produto> lista = new LinkedList<>();
        criarConexao();
        Statement excutaSql = con.createStatement();
        ResultSet res = excutaSql.executeQuery("select * from public."+tabela);  
        
        con.close(); // Possível erro: conexão fechada antes de processar os resultados
        
        while (res.next()) {
            int id = res.getInt("id");
            String nome = res.getString("nome");
            String descricao = res.getString("descricao");
            Double valor = res.getDouble("valor");
            lista.add(new Produto(id, nome, descricao, valor));   
        }
        return lista;
    }
}
