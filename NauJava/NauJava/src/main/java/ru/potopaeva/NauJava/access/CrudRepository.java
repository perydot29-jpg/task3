package ru.potopaeva.NauJava.access;

public interface CrudRepository<T,Id>{
    void create(T entity);
    T read(Id id);
    void update(T entity,Id id);
    void delete(Id id);
}
