package conexoes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class CriarTabela {

    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "123"; 

    

    public static void criarTabela() {

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, SENHA);
             Statement stmt = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS veiculo (
                    id SERIAL PRIMARY KEY,
                    nome VARCHAR(100),
                    marca VARCHAR(100),
                    cor VARCHAR(50),
                    km DOUBLE PRECISION,
                    valor DOUBLE PRECISION
                )
                """;

            stmt.executeUpdate(sql);
            System.out.println("Tabela 'veiculo' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
