package org.example.dao;

public interface Empdao {
    void add(int id, String name,double sal,String dept,long phone)throws Exception;
    void update(int id, String name,double sal,String dept,long phone)throws Exception;
    void delete(int id)throws Exception;
    void fetch(int id)throws Exception;
}
