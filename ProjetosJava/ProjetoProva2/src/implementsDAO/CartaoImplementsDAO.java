package implementsDAO;

import DAO.CartaoDAO;
import models.Cartao;

import java.util.List;

public class CartaoImplementsDAO extends _ImplementsGeneric<Cartao> implements CartaoDAO {
    @Override
    public Long save(Cartao entity) {
        String sql = "INSERT INTO cartao (num_cartao, CVV, tipo) VALUES (?, ?, ?) RETURNING id";
        return super.save(sql, stmt -> {
            stmt.setLong(1, entity.getId());
            stmt.setString(2, entity.getNumCartao());
            stmt.setInt(3, entity.getCvv());
            stmt.setInt(4, entity.getTipo());
        });
    }

    @Override
    public void update(Cartao entity) {
        String sql = "UPDATE cartao SET num_cartao = ?, CVV = ?, tipo = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setString(1, entity.getNumCartao());
            stmt.setInt(2, entity.getCvv());
            stmt.setInt(3, entity.getTipo());
            stmt.setLong(4, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM cartao WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Cartao> readAll() {
        String sql = "SELECT * FROM cartao";
        return super.readAll(sql, rs -> new Cartao(
                rs.getLong("id"),
                rs.getString("num_cartao"),
                rs.getInt("CVV"),
                rs.getInt("tipo")
        ));
    }
}
