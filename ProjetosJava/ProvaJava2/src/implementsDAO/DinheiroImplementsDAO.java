package implementsDAO;

import DAO.DinheiroDAO;
import DAO._GenericDAO;
import models.Dinheiro;

import java.util.List;

public class DinheiroImplementsDAO extends _ImplementsGeneric<Dinheiro> implements DinheiroDAO {

    public DinheiroImplementsDAO() {
        super(Dinheiro.class);
    }

    @Override
    public Long save(Dinheiro entity) {
        String sql = "INSERT INTO dinheiro (valorEntregado) VALUES (?) RETURNING id";
        return super.save(sql, stmt -> stmt.setDouble(1, entity.getValorEntregado()));
    }

    @Override
    public void update(Dinheiro entity) {
        String sql = "UPDATE dinheiro SET valorEntregado = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setDouble(1, entity.getValorEntregado());
            stmt.setLong(2, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM dinheiro WHERE id = ?";
        super.delete(sql, stmt -> stmt.setLong(1, id));
    }

    @Override
    public List<Dinheiro> readAll() {
        String sql = "SELECT * FROM dinheiro";
        return super.readAll(sql, rs -> new Dinheiro(
                rs.getLong("id"),
                rs.getDouble("valorEntregado")
        ));
    }
}
