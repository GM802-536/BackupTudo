package implementsDAO;

import DAO.FuncionarioDAO;
import models.Funcionario;
import models.Telefone;

import java.sql.SQLException;
import java.util.List;

public class FuncionarioImplementsDAO extends _ImplementsGeneric<Funcionario> implements FuncionarioDAO {
    public FuncionarioImplementsDAO() {
        super(Funcionario.class);
    }

    @Override
    public Long save(Funcionario funcionario) {
        String sqlFuncionario = "INSERT INTO funcionario (nome, cpf, rg, login_id) VALUES (?, ?, ?, ?) RETURNING id";
        Long funcionarioId = super.save(sqlFuncionario, stmt -> {
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getRg());
            stmt.setLong(4, funcionario.getLogin_id());
        });
        funcionario.setId(funcionarioId);

        return funcionarioId;
    }

    @Override
    public void update(Funcionario funcionario) {
        String sqlFuncionario = "UPDATE funcionario SET nome = ?, cpf = ?, rg = ?, login_id = ? WHERE id = ?";
        super.update(sqlFuncionario, stmt -> {
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getRg());
            stmt.setLong(4, funcionario.getLogin_id());
            stmt.setLong(5, funcionario.getId());
        });
    }

    @Override
    public void delete(Long id) {
        String sqlFuncionario = "DELETE FROM funcionario WHERE id = ?";
        super.delete(sqlFuncionario, stmt -> {
            stmt.setLong(1, id);
        });
    }

    @Override
    public List<Funcionario> readAll() {
        String sqlFuncionario = "SELECT * FROM funcionario";
        List<Funcionario> funcionarios = super.readAll(sqlFuncionario, rs -> new Funcionario(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("cpf"),
                rs.getString("rg"),
                rs.getLong("login_id"),
                null
        ));

        return funcionarios;

    }
}
