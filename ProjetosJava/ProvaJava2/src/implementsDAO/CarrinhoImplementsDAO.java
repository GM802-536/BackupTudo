package implementsDAO;

import DAO.CarrinhoDAO;
import models.Carrinho;
import models.IngredienteEscolha;

import java.util.List;

public class CarrinhoImplementsDAO extends _ImplementsGeneric<Carrinho> implements CarrinhoDAO {

    public CarrinhoImplementsDAO() {
        super(Carrinho.class);
    }

    @Override
    public Long save(Carrinho entity) {
        String sql = "INSERT INTO carrinho (quantidade, produto_id, ingrediente_id) VALUES (?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setInt(1, entity.getQtd());
            stmt.setLong(2,entity.getProduto_id());
            stmt.setLong(3, entity.getIngredienteEscolha().getId());
        });
    }

    @Override
    public void update(Carrinho entity) {
        String sql = "UPDATE carrinho SET quantidade = ?, produto_id = ?, ingrediente_id = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setInt(1, entity.getQtd());
            stmt.setLong(2,entity.getProduto_id());
            stmt.setLong(3, entity.getIngredienteEscolha().getId());
            stmt.setLong(4, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM carrinho WHERE id = ?";
        super.delete(sql, stmt ->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Carrinho> readAll() {
        String sql = "SELECT * FROM carrinho";
        return super.readAll(sql, rs -> new Carrinho(
                rs.getLong("id"),
                rs.getInt("quantidade"),
                rs.getLong("cliente_id"),
                new IngredienteEscolha(rs.getLong("ingrediente_id"), null, null)
        ));
    }
}
