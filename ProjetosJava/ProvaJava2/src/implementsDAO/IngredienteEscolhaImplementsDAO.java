package implementsDAO;

import DAO.IngredienteEscolhaDAO;
import models.IngredienteEscolha;

import java.util.List;

public class IngredienteEscolhaImplementsDAO extends _ImplementsGeneric<IngredienteEscolha> implements IngredienteEscolhaDAO {
    public IngredienteEscolhaImplementsDAO() {
        super(IngredienteEscolha.class);
    }

    @Override
    public Long save(IngredienteEscolha entity) {
        String sql = "INSERT INTO ingredientes_escolha DEFAULT VALUES RETURNING id";
        return super.save(sql, null);
    }

    @Override
    public void update(IngredienteEscolha entity) {
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM ingredientes_escolha WHERE id = ?";
        super.delete(sql, stmt ->{
            stmt.setLong(1,id);
        });
    }

    @Override
    public List<IngredienteEscolha> readAll() {
        String sql = "SELECT * FROM ingredientes_escolha";
        return super.readAll(sql, rs -> new IngredienteEscolha(
                rs.getLong("id"), null,null
        ));
    }
}
