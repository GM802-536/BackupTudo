package implementsDAO;

import DAO.CupomDAO;
import models.Cupom;

import java.sql.Date;
import java.util.List;

public class CupomImplementsDAO extends _ImplementsGeneric<Cupom> implements CupomDAO {

    public CupomImplementsDAO() {
        super(Cupom.class);
    }

    @Override
    public Long save(Cupom entity) {
        String sql = "INSERT INTO cupom (valor, codigo, data) VALUES (?, ?, ?) RETURNING id";
        return super.save(sql, stmt -> {
                stmt.setDouble(1, entity.getValorCupom());
                stmt.setString(2, entity.getCodigo());
                stmt.setDate(3, Date.valueOf(entity.getValidade()));
        });
    }

    @Override
    public void update(Cupom entity) {
        String sql = "UPDATE cupom SET valor_cupom = ?, codigo = ?, validade = ? WHERE id = ?";
        super.update(sql, stmt -> {
                stmt.setDouble(1, entity.getValorCupom());
                stmt.setString(2, entity.getCodigo());
                stmt.setDate(3, Date.valueOf(entity.getValidade()));
                stmt.setLong(4, entity.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM cupom WHERE id = ?";
        super.delete(sql, stmt -> {
                stmt.setLong(1, id);
        });
    }

    @Override
    public List<Cupom> readAll() {
        String sql = "SELECT * FROM cupom";
        return super.readAll(sql, rs-> new Cupom(
                rs.getLong("id"),
                rs.getDate("data").toLocalDate(),
                rs.getDouble("valor"),
                rs.getString("codigo"),
                null
        ));
    }
}
