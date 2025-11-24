package implementsDAO;

import DAO.DeliveryDAO;
import DAO._GenericDAO;
import models.Delivery;

import java.util.List;

public class DeliveryImplementsDAO extends _ImplementsGeneric<Delivery> implements DeliveryDAO {

    public DeliveryImplementsDAO() {
        super(Delivery.class);
    }

    @Override
    public Long save(Delivery delivery) {
        String sql = "INSERT INTO delivery (chaveEntrega, numero, complemento, endereco_id) VALUES (?, ?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setString(1, delivery.getChaveEntrega());
            stmt.setLong(2, delivery.getNumero());
            stmt.setString(3, delivery.getComplemento());
            stmt.setLong(4, delivery.getEndereco_id());
        });
    }

    @Override
    public void update(Delivery delivery) {
        String sql = "UPDATE delivery SET chaveEntrega = ?, numero = ?, complemento = ?, endereco_id = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setString(1, delivery.getChaveEntrega());
            stmt.setLong(2, delivery.getNumero());
            stmt.setString(3, delivery.getComplemento());
            stmt.setLong(4, delivery.getEndereco_id());
            stmt.setLong(5, delivery.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM delivery WHERE id = ?";
        super.delete(sql, stmt ->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Delivery> readAll() {
        String sql = "SELECT * FROM delivery";

        return super.readAll(sql, rs -> new Delivery(
                rs.getLong("id"),
                rs.getString("chaveEntrega"),
                rs.getLong("numero"),
                rs.getString("complemento"),
                rs.getLong("endereco_id")
        ));
    }
}
