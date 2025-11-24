package DAO;

import models.Telefone;

import java.sql.SQLException;
import java.util.List;

public interface TelefoneDAO extends _GenericDAO<Telefone, Long> {
    List<Telefone> readByFuncionarioId(Long id) throws SQLException;
    List<Telefone> readByClienteId(Long id) throws SQLException;
    Long saveIdFuncionario(Telefone telefone) throws SQLException;
    Long saveIdCliente(Telefone telefone) throws SQLException;
}
