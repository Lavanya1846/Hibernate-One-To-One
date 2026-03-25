package com.mavenproject.Hibernate.Hibernate_One_To_One;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter name, email, phone of a student");
       Students student = new Students(sc.next(),sc.next(),sc.next());
       System.out.println("Enter city,street,state,zipcode of students address");
       Address address = new Address(sc.next(),sc.next(),sc.next(),sc.next());
       student.setAddress(address);
       
       // Hibernate Steps:
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       Session session=factory.openSession();
       Transaction transaction = session.beginTransaction();
       session.persist(student);
       transaction.commit();
       session.close();
       factory.close();
       sc.close();
       
    }
}
