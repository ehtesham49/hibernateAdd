package com.kodnest.thirdProject;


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
         
         Student obj = session.get(Student.class, 1);
         
         if(obj != null) {
        	 session.remove(obj);
        	 System.out.println("Student deleted Sucessfully");
         } else {
        	 System.out.println("Student doesnot exists");
         }
         
         transaction.commit();
         session.close();
         factory.close();
        
    }
}
