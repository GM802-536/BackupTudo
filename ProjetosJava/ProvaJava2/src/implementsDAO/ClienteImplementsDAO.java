package implementsDAO;

import DAO.ClienteDAO;
import models.Cliente;

import java.util.List;

public class ClienteImplementsDAO extends _ImplementsGeneric<Cliente> implements ClienteDAO {

    public ClienteImplementsDAO() {
        super(Cliente.class);
    }

    @Override
    public Long save(Cliente entity) {
        String sql = "INSERT INTO cliente (nome) VALUES (?)";
        Long id = super.save(sql, stmt -> {
            stmt.setString(1, entity.getNome());
        });
        return id;
    }

    @Override
    public void update(Cliente entity) {
        String sql = "UPDATE cliente SET nome = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setString(1, entity.getNome());
            stmt.setLong(2, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM cliente WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Cliente> readAll() {
        String sql = "SELECT * FROM cliente";
        List<Cliente> clientes = super.readAll(sql, rs -> new Cliente(
                rs.getLong("id"),
                rs.getString("nome"),
                null,
                null,
                null
        ));
        return clientes;
    }
}
