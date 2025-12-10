package com.hibernate.firstProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

   	 Configuration configuration = new Configuration();
   	 configuration.configure("hibernate.cfg.xml");
   	   
   	   
     SessionFactory factory = configuration.buildSessionFactory();
       
     Session session = factory.openSession();
        
     Transaction transaction = session.beginTransaction();
     
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter name,marks and email");
     Student obj = new Student(sc.next(),sc.nextInt(),sc.next());
     
     session.persist(obj);
     
     transaction.commit();
     
     session.close();
     factory.close();
    }
}
