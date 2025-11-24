package implementsDAO;

import DAO.BairroDAO;
import models.Bairro;

import java.util.List;

public class BairroImplementsDAO extends _ImplementsGeneric<Bairro> implements BairroDAO {

    public BairroImplementsDAO() {
        super(Bairro.class);
    }

    @Override
    public Long save(Bairro bairro) {
            String sql = "INSERT INTO bairro (nome) VALUES (?) RETURNING id";
            return super.save(sql, stmt -> {
                stmt.setString(1, bairro.getNome());
            });
    }

    @Override
    public void update(Bairro bairro) {
        String sql = "UPDATE bairro SET nome = ? WHERE id = ?";
        super.update(sql, stmt-> {
            stmt.setString(1, bairro.getNome());
            stmt.setLong(2, bairro.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM bairro WHERE id = ?";
        super.delete(sql, stmt->{
                stmt.setLong(1, id);
        });
    }

    @Override
    public List<Bairro> readAll() {
        String sql = "SELECT * FROM bairro";
        return super.readAll(sql, rs-> new Bairro(
                rs.getLong("id"),
                rs.getString("nome")
        ));
    }

}

