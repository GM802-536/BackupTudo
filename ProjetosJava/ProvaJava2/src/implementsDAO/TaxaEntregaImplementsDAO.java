package implementsDAO;

import DAO.TaxaEntregaDAO;
import models.TaxaEntrega;

import java.util.List;

public class TaxaEntregaImplementsDAO extends _ImplementsGeneric<TaxaEntrega> implements TaxaEntregaDAO {

    public TaxaEntregaImplementsDAO() {
        super(TaxaEntrega.class);
    }

    @Override
    public Long save(TaxaEntrega entity) {
        String sql = "INSERT INTO taxa_entrega (taxa_entrega, endereco_id) VALUES (?, ?)";
        return super.save(sql, stmt->{
            stmt.setDouble(1, entity.getTaxa_entrega());
            stmt.setLong(2, entity.getEndereco_id());
        });
    }

    @Override
    public void update(TaxaEntrega entity) {
        String sql = "UPDATE taxa_entrega SET taxa_entrega = ?, endereco_id = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setDouble(1, entity.getTaxa_entrega());
            stmt.setLong(2, entity.getEndereco_id());
            stmt.setLong(3, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM taxa_entrega WHERE id = ?";
        super.delete(sql, stmt->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<TaxaEntrega> readAll() {
        String sql = "SELECT * FROM taxa_entrega";
        return super.readAll(sql, resultSet -> new TaxaEntrega(
                resultSet.getLong("id"),
                resultSet.getDouble("taxa_entrega"),
                resultSet.getLong("endereco_id")
        ));
    }
}
