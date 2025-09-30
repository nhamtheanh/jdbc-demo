package dao;

import java.util.ArrayList;

public interface DAOInterface<T> {
    public int add(T t);
    public int update(T t);
    public int delete(T t);
    public ArrayList<T> getAll();
    public T selectById(T id);
    public ArrayList<T> selectByCondition(String condition);
}
