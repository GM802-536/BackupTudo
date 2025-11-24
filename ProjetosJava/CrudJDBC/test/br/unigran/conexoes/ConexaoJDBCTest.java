/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package br.unigran.conexoes;

import br.unigran.models.Produto;
import java.sql.SQLException;
import org.junit.Test;

/**
 *
 * @author andre
 */
public class ConexaoJDBCTest {
    
    public ConexaoJDBCTest() {
    }
    @Test
    public void testCriarConexao() throws SQLException {
        ConexaoJDBC con = new ConexaoJDBC();
        con.salvar(new Produto(0,"cafe","",0d));
        
    
    }

}
