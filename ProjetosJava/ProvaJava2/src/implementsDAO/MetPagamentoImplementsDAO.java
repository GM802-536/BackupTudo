package implementsDAO;

import DAO.MetPagamentoDAO;
import models.Cartao;
import models.Dinheiro;
import models.MetPagamento;

import java.util.List;

public class MetPagamentoImplementsDAO extends _ImplementsGeneric<MetPagamento> implements MetPagamentoDAO {

    public MetPagamentoImplementsDAO() {
        super(MetPagamento.class);
    }

    @Override
    public Long save(MetPagamento entity) {
        String sql = "INSERT INTO metPagamento (pix, dinheiro_id, cartao_id) VALUES (?, ?, ?) RETURNING id";
        return super.save(sql, stmt->{
            stmt.setString(1, entity.getPix());
            stmt.setLong(2,entity.getDinheiro().getId());
            stmt.setLong(3, entity.getCartao().getId());
        });
    }

    @Override
    public void update(MetPagamento entity) {
        String sql = "UPDATE metPagamento SET pix = ?, dinheiro_id = ?, cartao_id = ? WHERE id = ?";
        super.update(sql, stmt->{
            stmt.setString(1, entity.getPix());
            stmt.setLong(2,entity.getDinheiro().getId());
            stmt.setLong(3, entity.getCartao().getId());
            stmt.setLong(4, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM metPagamento WHERE id = ?";
        super.delete(sql, stmt->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<MetPagamento> readAll() {
        String sql = "SELECT * FROM metPagamento";
        return super.readAll(sql, resultSet -> new MetPagamento(
                resultSet.getLong("id"),
                resultSet.getString("pix"),
                new Dinheiro(resultSet.getLong("dinheiro_id"), null),
                new Cartao(resultSet.getLong("cartao_id"), null, null, null),
                null
                )
        );
    }
}
