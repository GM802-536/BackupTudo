package implementsDAO;

import DAO.TelefoneDAO;
import models.Telefone;

import java.sql.SQLException;
import java.util.List;

public class TelefoneImplementsDAO extends _ImplementsGeneric<Telefone> implements TelefoneDAO {
    public TelefoneImplementsDAO() {
        super(Telefone.class);
    }

    @Override
    public Long save(Telefone telefone) {
        return null;
    }

    public Long saveIdFuncionario(Telefone telefone) {
        String sql = "INSERT INTO telefone (numero, dd, funcionario_id) VALUES (?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setString(1, telefone.getNumero());
            stmt.setString(2, telefone.getDd());
            stmt.setLong(3, telefone.getFuncionario_id());
        });
    }

    public Long saveIdCliente(Telefone telefone) {
        String sql = "INSERT INTO telefone (numero, dd, cliente_id) VALUES (?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setString(1, telefone.getNumero());
            stmt.setString(2, telefone.getDd());
            stmt.setLong(3, telefone.getCliente_id());
        });
    }


    @Override
    public void update(Telefone entity) {
        String sql = "UPDATE telefone SET numero = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setString(1, entity.getDd());
            stmt.setString(2, entity.getNumero());
            stmt.setLong(3, entity.getFuncionario_id());
            stmt.setLong(4, entity.getCliente_id());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM telefone WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });

    }

    @Override
    public List<Telefone> readAll() {
        String sql = "SELECT * FROM telefone";
        return super.readAll(sql, rs -> new Telefone(
                rs.getLong("id"),
                rs.getString("numero").substring(0,2),
                rs.getString("numero"),
                rs.getLong("funcionario_id"),
                rs.getLong("cliente_id")
        ));
    }

    @Override
    public List<Telefone> readByFuncionarioId(Long id) throws SQLException {
        String sql = "SELECT * FROM telefone WHERE funcionario_id = ?";
        return super.read(sql, stmt ->{
            stmt.setLong(1, id);
        }, rs -> new Telefone(
                rs.getLong("id"),
                rs.getString("numero").substring(0,2),
                rs.getString("numero"),
                id,
                null
                )
        );
    }

    @Override
    public List<Telefone> readByClienteId(Long id) throws SQLException {
        String sql = "SELECT * FROM telefone WHERE cliente_id = ?";
        return super.read(sql, stmt ->{
                    stmt.setLong(1, id);
                }, rs -> new Telefone(
                        rs.getLong("id"),
                        rs.getString("numero").substring(0,2),
                        rs.getString("numero"),
                        null,
                        id
                )
        );
    }
}
