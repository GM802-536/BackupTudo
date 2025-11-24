package implementsDAO;

import bancoDados.Conexao;

import java.sql.*;
import java.util.List;

public abstract class _ImplementsGeneric<E> {
    private Class<E> entityType;
    public _ImplementsGeneric(Class<E> entityType) {
        this.entityType = entityType;
    }

    public Long save (String sql, SQLConsumer<PreparedStatement> statementFiller){
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            statementFiller.accept(stmt);
            stmt.executeUpdate();
            Long id = getGeneratedId(stmt);
            System.out.println("Entidade " + entityType.getSimpleName() + " salva com sucesso!");
            return id;

        } catch (
                SQLException e) {
            throw new RuntimeException("Erro ao salvar entidade " + entityType.getSimpleName() + ": " + e.getMessage(), e);
        }

    }

    public void update (String sql, SQLConsumer<PreparedStatement> statementFiller){
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            statementFiller.accept(stmt);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Entidade Atualizada com sucesso!");
            } else {
                System.out.println("Nenhuma entidade encontrada para atualização.");
            }

        } catch (
                SQLException e) {
            throw new RuntimeException("Erro ao atualizar entidade." + e.getMessage(), e);
                }
    }

    public void delete (String sql, SQLConsumer<PreparedStatement> statementFiller){
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            statementFiller.accept(stmt);
            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Entidade deletada com sucesso!");
            } else {
                System.out.println("Nenhuma entidade encontrada para exclusão." );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<E> readAll (String sql, SQLFunction<ResultSet, E> entityMapper){
        List<E> entities = new java.util.ArrayList<>();
        try(Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                entities.add(entityMapper.apply(rs));
            }
            System.out.println("Entidades " + entityType.getSimpleName() + " recuperadas com sucesso!");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao recuperar entidades. " + e.getMessage(), e);
        }
        return entities;
    }

    public List<E> read(String sql, SQLConsumer<PreparedStatement> stmtFiller, SQLFunction<ResultSet, E> entityMapper) throws SQLException {
        List<E> entities = new java.util.ArrayList<>();
        try(Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmtFiller.accept(stmt);
            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    entities.add(entityMapper.apply(rs));
                }
            }

            System.out.println("Entidades " + entityType.getSimpleName() + " recuperadas com sucesso!");
        }catch(SQLException e) {
            throw new RuntimeException("Erro ao recuperar entidades. " + e.getMessage(), e);
        }
        return entities;
    }

    protected Long getGeneratedId(PreparedStatement stmt) throws SQLException {
        try(ResultSet rs = stmt.getGeneratedKeys()) {
            if(rs.next()) {
                return rs.getLong(1);
            }else{
                throw new SQLException("Erro ao recuperar ID gerado.");
            }
        }
    }

}

@FunctionalInterface
interface SQLConsumer<T> {
    void accept(T t) throws SQLException;
}

@FunctionalInterface
interface SQLFunction<T, R>{
    R apply(T t) throws SQLException;
}


