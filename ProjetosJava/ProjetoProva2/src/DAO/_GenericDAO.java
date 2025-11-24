package DAO;

import java.util.List;

public interface _GenericDAO<T, ID> {

    Long save(T entity);
    void update(T entity);
    void delete(Long id);
    List<T> readAll();
}
