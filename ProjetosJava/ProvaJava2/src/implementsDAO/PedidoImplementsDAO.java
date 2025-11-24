package implementsDAO;

import DAO.PedidoDAO;
import models.Pedido;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class PedidoImplementsDAO extends _ImplementsGeneric<Pedido> implements PedidoDAO {
    public PedidoImplementsDAO() {
        super(Pedido.class);
    }

    @Override
    public Long save(Pedido entity) {
        String sql = "INSERT INTO pedido (hora_pedido, " +
                "cliente_id, numero_pedido, data_pedido) " +
                "VALUES (?, ?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setTime(1, Time.valueOf(entity.getHora_pedido()));
            stmt.setLong(2, entity.getCliente_id());
            stmt.setString(3, entity.getNumero_pedido());
            stmt.setDate(4, Date.valueOf(entity.getData_pedido()));
        });
    }

    @Override
    public void update(Pedido entity) {
        String sql = "UPDATE pedido SET hora_pedido=?, cliente_id=?, numero_pedido=?, data_pedido=? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setTime(1, Time.valueOf(entity.getHora_pedido()));
            stmt.setLong(2, entity.getCliente_id());
            stmt.setString(3, entity.getNumero_pedido());
            stmt.setDate(4, Date.valueOf(entity.getData_pedido()));
            stmt.setLong(5, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM pedido WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Pedido> readAll() {
        String sql = "SELECT * FROM pedido";
        return super.readAll(sql, rs -> new Pedido(
                rs.getLong("id"),
                rs.getTime("hora_pedido").toLocalTime(),
                rs.getString("numero_pedido"),
                rs.getDate("data_pedido").toLocalDate(),
                rs.getLong("cliente_id"),
                null,
                null,
                null,
                null,
                null
                ));
    }
}
