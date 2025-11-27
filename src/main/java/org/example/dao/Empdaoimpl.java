package org.example.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.config.JPAconfigClass;
import org.example.entity.Employee;
import org.example.exception.EmployeeNotFoundException;
import org.example.exception.InvalidPhoneNumberException;

import java.util.List;

public class Empdaoimpl implements Empdao {

    @Override
    public void add(int id, String name, double sal, String dept, long phone) throws Exception {

        EntityManager em = JPAconfigClass.config1();
        EntityTransaction t1 = em.getTransaction();
        Employee e = new Employee(id, name, sal, dept, phone);

        if (e.getPhone() != 10) {
            throw new InvalidPhoneNumberException("enter valid phone number");
        }
//
//        if(e!=null){
//            throw new EmployeeAlreadyExistException("id already exists");
//        }

        t1.begin();
        em.persist(e);
        t1.commit();
        em.close();
        System.out.println("added successfully");
    }

    @Override
    public void update(int id, String name, double sal, String dept, long phone) throws Exception {

        EntityManager em = JPAconfigClass.config1();
        EntityTransaction t1 = em.getTransaction();
        Employee e1 = em.find(Employee.class, id);

        if (e1 == null) {
            throw new EmployeeNotFoundException("Student with id not found");
        }
//        e1.setId(id);
        e1.setName(name);
        e1.setSal(sal);
        e1.setDept(dept);
        t1.begin();
        em.merge(e1);
        t1.commit();

        em.close();
        System.out.println("updated successfully");

    }

    @Override
    public void delete(int id) throws Exception {

        EntityManager em = JPAconfigClass.config1();
        EntityTransaction t1 = em.getTransaction();
        Employee e1 = em.find(Employee.class, id);
        if (e1 == null) {
            throw new EmployeeNotFoundException("Student with id not found");
        }
        t1.begin();
        em.remove(e1);
        t1.commit();
        em.close();
        System.out.println("record deleted");

    }

    @Override
    public void fetch(int id) throws Exception {

        EntityManager em = JPAconfigClass.config1();
        EntityTransaction t1 = em.getTransaction();
        Employee e1 = em.find(Employee.class, id);
        if (e1 == null) {
            throw new EmployeeNotFoundException("Student with id not found");
        }
        System.out.println(e1);
        em.close();

        System.out.println("fetched successfully");

    }

    public void cacheOne(int id5) {
        EntityManager em = JPAconfigClass.config1();
        EntityTransaction t1 = em.getTransaction();
        Employee employee1 = em.find(Employee.class, id5);
        Employee employee = em.find(Employee.class, id5);
        System.out.println(employee);
        System.out.println(employee1);
        em.close();
    }

    public void cacheTwo(int id6) {
//        EntityManager em = JPAconfigClass.config1();

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vaishu");
        EntityManager em = emf.createEntityManager();
        Employee employee = em.find(Employee.class, id6);
        System.out.println(employee);
        em.close();

        EntityManager em1 = emf.createEntityManager();
        Employee employee2 = em1.find(Employee.class, id6);
        System.out.println(employee2);
        em1.close();

        emf.close();
    }

        public void viewAllEmployees() throws EmployeeNotFoundException {
            EntityManager em = JPAconfigClass.config1();
            EntityTransaction t1 = em.getTransaction();

            List<Employee> list = em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
            if (list.isEmpty()) throw new EmployeeNotFoundException("No Employees exist in the database!");
            System.out.println("\n---- All Employees ----");
            list.forEach(System.out::println);
            em.close();
        }

}
