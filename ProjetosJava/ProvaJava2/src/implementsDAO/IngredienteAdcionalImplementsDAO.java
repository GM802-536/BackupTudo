package implementsDAO;

import models.IngredienteAdicional;

import java.util.List;

public class IngredienteAdcionalImplementsDAO extends _ImplementsGeneric<IngredienteAdicional> implements DAO.IngredienteAdicionalDAO {
    public IngredienteAdcionalImplementsDAO() {
        super(IngredienteAdicional.class);
    }

    @Override
    public Long save(IngredienteAdicional entity) {
        String sql = "INSERT INTO ingredientes_adicional (nome, valor) VALUES (?, ?) RETURNING id";
        return super.save(sql, stmt ->{
            stmt.setString(1, entity.getNome());
            stmt.setDouble(2, entity.getValor());
        });
    }

    @Override
    public void update(IngredienteAdicional entity) {
        String sql = "UPDATE ingredientes_adicional SET nome = ?, valor = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setString(1, entity.getNome());
            stmt.setDouble(2, entity.getValor());
            stmt.setLong(3, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM ingredientes_adicional WHERE id = ?";
        super.delete(sql, stmt->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<IngredienteAdicional> readAll() {
        String sql = "SELECT * FROM ingredientes_adicional";
        return super.readAll(sql, rs -> new IngredienteAdicional(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getDouble("valor")
        ));
    }
}
