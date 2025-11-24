package implementsDAO;

import DAO.EnderecoDAO;
import DTO.EnderecoDTO;
import models.Endereco;

import java.util.List;

public class EnderecoImplementsDAO extends _ImplementsGeneric<Endereco> implements EnderecoDAO {

    public EnderecoImplementsDAO() {
        super(Endereco.class);
    }

    @Override
    public Long save(Endereco entity) {
        String sql = "INSERT INTO endereco (rua, cep, bairro_id) VALUES (?, ?, ?)";
        return super.save(sql, stmt -> {
            stmt.setString(1, entity.getRua());
            stmt.setString(2, entity.getCep());
            stmt.setLong(3, entity.getBairro_id());
        });
    }

   @Override
    public void update(Endereco entity) {
        String sql = "UPDATE endereco SET rua = ?, cep = ?, bairro_id = ? WHERE id = ?";
        super.update(sql, stmt -> {
            stmt.setString(1, entity.getRua());
            stmt.setString(2, entity.getCep());
            stmt.setLong(3, entity.getBairro_id());
            stmt.setLong(4, entity.getId());
        });

    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM endereco WHERE id = ?";
        super.delete(sql, stmt -> {
            stmt.setLong(1, id);
        });

    }

    @Override
    public List<Endereco> readAll() {
        String sql = "SELECT * FROM endereco";
        return super.readAll(sql, rs -> new Endereco(
                rs.getLong("id"),
                rs.getString("rua"),
                rs.getString("cep"),
                rs.getDouble("distancia"),
                rs.getLong("bairro_id"),
                null
        ));
    }

}
