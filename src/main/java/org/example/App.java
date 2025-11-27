package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.dao.Empdaoimpl;
import org.example.exception.EmployeeNotFoundException;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vaishu");
//        EntityManager em = emf.createEntityManager();
//        EntityTransaction et = em.getTransaction();

        Empdaoimpl crud = new Empdaoimpl();
        Scanner sc = new Scanner(System.in);


            System.out.println("Hi user , This is Employee management System");

            System.out.println("1--> Add Employee");
            System.out.println("2--> Fetch by Id");
            System.out.println("3--> Remove by id");
            System.out.println("4--> Update Employee");
            System.out.println("5--> for cache1");
            System.out.println("6--> for cache2");
            System.out.println("7--> view all employees");
            System.out.println("\nChoose operation : ");


            int n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.println("enter id");
                    int id = sc.nextInt();
                    System.out.println("enter name");
                    String name = sc.next();
                    System.out.println("enter sal");
                    double sal = sc.nextDouble();
                    System.out.println("enter dept");
                    String dept = sc.next();
                    System.out.println("enter number");
                    long phone = sc.nextLong();

                    try {
                        crud.add(id, name, sal, dept, phone);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;


                case 2:
                    System.out.println("enter id");
                    int f = sc.nextInt();
                    try {
                        crud.fetch(f);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
//
                case 3:
                    System.out.println("enter id");
                    id = sc.nextInt();
                    try {
                        crud.delete(id);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;


                case 4:
                    System.out.println("enter id");
                    id = sc.nextInt();
                    System.out.println("enter name");
                    name = sc.next();
                    System.out.println("enter salary");
                    sal = sc.nextDouble();
                    System.out.println("enter dept");
                    dept = sc.next();
                    System.out.println("enter phone");
                    phone = sc.nextLong();

                    try {
                        crud.update(id, name, sal, dept, phone);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println(" Enter the id for 1st caching");
                    id = sc.nextInt();
                    crud.cacheOne(id);
                    break;

                case 6:
                    System.out.println(" Enter the id for 2st caching");
                    id = sc.nextInt();
                    crud.cacheTwo(id);
                    break;

                case 7:
                    try {
                        crud.viewAllEmployees();
                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
                    }

                default:
                    System.out.println("exit ");
            }
        }
    }

