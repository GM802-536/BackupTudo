package implementsDAO;

import DAO.IngredienteRemoverDAO;
import models.IngredienteRemover;

import java.util.List;

public class IngredienteRemoverImplementsDAO extends _ImplementsGeneric<IngredienteRemover> implements IngredienteRemoverDAO {
    public IngredienteRemoverImplementsDAO() {
        super(IngredienteRemover.class);
    }

    @Override
    public Long save(IngredienteRemover entity) {
        String sql = "INSERT INTO ingredientes_remover(nome) VALUES (?) RETURNING id";
        return super.save(sql, stmt ->{
            stmt.setString(1, entity.getNome());
        });
    }

    @Override
    public void update(IngredienteRemover entity) {
        String sql = "UPDATE ingredientes_remover SET nome = ? WHERE id = ?";
        super.update(sql, stmt ->{
            stmt.setString(1, entity.getNome());
            stmt.setLong(2, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM ingredientes_remover WHERE id = ?";
        super.delete(sql, stmt ->{
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<IngredienteRemover> readAll() {
        String sql = "SELECT * FROM ingredientes_remover";
        return super.readAll(sql, rs -> new IngredienteRemover(
                rs.getLong("id"),
                rs.getString("nome")
        ));
    }
}
