package implementsDAO;

import DAO.ReembolsoDAO;
import models.Reembolso;

import java.util.List;

public class ReembolsoImplementsDAO extends _ImplementsGeneric<Reembolso> implements ReembolsoDAO {
    public ReembolsoImplementsDAO() {
        super(Reembolso.class);
    }

    @Override
    public Long save(Reembolso entity) {
        String sql = "INSERT INTO reembolso (motivo, pedido_id) VALUES (?, ?) RETURNING id";
        return super.save(sql, stmt -> {
            stmt.setString(1, entity.getMotivo());
            stmt.setLong(2, entity.getPedido_id());
        });
    }

    @Override
    public void update(Reembolso entity) {
        String sql = "UPDATE reembolso SET pedido_id = ?, motivo = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setLong(1, entity.getPedido_id());
            stmt.setString(2, entity.getMotivo());
            stmt.setLong(3, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM reembolso WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Reembolso> readAll() {
        String sql = "SELECT * FROM reembolso";
        return super.readAll(sql,rs -> new Reembolso(
                rs.getLong("id"),
                rs.getString("motivo"),
                rs.getLong("pedido_id")
        ));
    }
}
