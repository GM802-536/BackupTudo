package implementsDAO;

import models.Pagamento;

import java.util.List;

public class PagamentoImplementsDAO extends _ImplementsGeneric<Pagamento> implements DAO.PagamentoDAO {
    public PagamentoImplementsDAO() {
        super(Pagamento.class);
    }

    @Override
    public Long save(Pagamento entity) {
        String sql="INSERT INTO pagamento (met_pagamento_id, cupom_id, pedido_id) VALUES (?, ?, ?)RETURNING id";
        return super.save(sql, stmt -> {
            stmt.setLong(1,entity.getMetPagamento_id());
            stmt.setLong(2,entity.getCupom_id());
            stmt.setLong(3,entity.getPedido_id());
        });
    }

    @Override
    public void update(Pagamento entity) {
        String sql="UPDATE pagamento SET met_pagamento_id = ?, cupom_id = ?, pedido_id = ? WHERE id = ?";
        super.update(sql, stmt->{
            stmt.setLong(1,entity.getMetPagamento_id());
            stmt.setLong(2,entity.getCupom_id());
            stmt.setLong(3,entity.getPedido_id());
            stmt.setLong(4,entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql="DELETE FROM pagamento WHERE id = ?";
        super.delete(sql, stmt->{
            stmt.setLong(1,id);
        });
    }

    @Override
    public List<Pagamento> readAll() {
        String sql="SELECT * FROM pagamento";
        return super.readAll(sql, rs -> new Pagamento(
                rs.getLong("id"),
                rs.getLong("met_pagamento_id"),
                rs.getLong("cupom_id"),
                rs.getLong("pedido_id")
        ));
    }
}
