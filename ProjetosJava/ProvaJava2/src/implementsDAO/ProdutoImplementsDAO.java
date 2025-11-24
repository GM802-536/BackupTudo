package implementsDAO;

import DAO.ProdutoDAO;
import models.Produto;

import java.util.List;

public class ProdutoImplementsDAO extends _ImplementsGeneric<Produto> implements ProdutoDAO {
    public ProdutoImplementsDAO() {
        super(Produto.class);
    }

    @Override
    public Long save(Produto entity) {
        String sql = "INSERT INTO produto (nome, valor) VALUES (?, ?)";
        return super.save(sql, stmt -> {
            stmt.setString(1, entity.getNome());
            stmt.setDouble(2, entity.getValorUnitario());
        });
    }

    @Override
    public void update(Produto entity) {
        String sql = "UPDATE produto SET nome = ?, valor_unitario = ? WHERE id = ?";
        super.update(sql, stmt->{
            stmt.setString(1, entity.getNome());
            stmt.setDouble(2, entity.getValorUnitario());
            stmt.setLong(3, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        super.delete(sql, stmt->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Produto> readAll() {
        String sql = "SELECT * FROM produto";
        return super.readAll(sql, rs -> new Produto(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getDouble("valor"),
                null
                )
        );
    }
}
