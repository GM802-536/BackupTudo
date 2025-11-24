package implementsDAO;

import DAO.EntregaDAO;
import models.Entrega;
import models.TipoEntrega;

import java.util.List;

public class EntregaImplementsDAO extends _ImplementsGeneric<Entrega> implements EntregaDAO {

    public EntregaImplementsDAO() {
        super(Entrega.class);
    }

    @Override
    public Long save(Entrega entrega) {
        String sql = "INSERT INTO entrega (tipoEntrega, cliente_id, pedido_id) VALUES (?, ?, ?)";
        return super.save(sql, stmt ->{
            stmt.setString(1, String.valueOf(entrega.getTipoEntrega()));
            stmt.setLong(2, entrega.getCliente_id());
            stmt.setLong(3, entrega.getPedido_id());
        });
    }

    @Override
    public void update(Entrega entity) {
        String sql = "UPDATE entrega SET tipoEntrega = ?, cliente_id = ?, pedido_id = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setString(1, String.valueOf(entity.getTipoEntrega()));
            stmt.setLong(2, entity.getCliente_id());
            stmt.setLong(3, entity.getPedido_id());
            stmt.setLong(4, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM entrega WHERE id = ?";
        super.delete(sql, stmt ->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Entrega> readAll() {
        return super.readAll("SELECT * FROM entrega", rs -> new Entrega(
                rs.getLong("id"),
                TipoEntrega.valueOf(rs.getString("tipoEntrega")),
                rs.getLong("cliente_id"),
                rs.getLong("pedido_id"),
                null,
                null
        ));
    }
}
