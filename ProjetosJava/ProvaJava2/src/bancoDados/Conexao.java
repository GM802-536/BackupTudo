package bancoDados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static String URL = "jdbc:postgresql://localhost:5432/projeto_prova2";
    private static String USUARIO = "postgres";
    private static String SENHA = "123";

    public static Connection getConnection (){
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
