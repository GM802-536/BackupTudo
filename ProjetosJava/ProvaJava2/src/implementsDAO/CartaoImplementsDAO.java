package implementsDAO;

import DAO.CartaoDAO;
import models.Cartao;

import java.util.List;

public class CartaoImplementsDAO extends _ImplementsGeneric<Cartao> implements CartaoDAO {
    public CartaoImplementsDAO() {
        super(Cartao.class);
    }

    @Override
    public Long save(Cartao entity) {
        String sql = "INSERT INTO cartao (numero, CVV, tipo) VALUES (?, ?, ?) RETURNING id";
        return super.save(sql, stmt -> {
            stmt.setString(1, entity.getNumCartao());
            stmt.setInt(2, entity.getCvv());
            stmt.setString(3, entity.getTipo());
        });
    }

    @Override
    public void update(Cartao entity) {
        String sql = "UPDATE cartao SET num_cartao = ?, CVV = ?, tipo = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setString(1, entity.getNumCartao());
            stmt.setInt(2, entity.getCvv());
            stmt.setString(3, entity.getTipo());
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
                rs.getString("numero"),
                rs.getInt("CVV"),
                rs.getString("tipo")
        ));
    }
}
