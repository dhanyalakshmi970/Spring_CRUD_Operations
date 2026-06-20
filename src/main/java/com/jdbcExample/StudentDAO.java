package com.jdbcExample;

import java.util.List;

public interface StudentDAO {
    public void save(Student student) ;
    public List<Student> findAll() ;
    public void update(Student student) ;
    public void delete(int id) ;
}
