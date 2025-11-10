package com.shivanand.Room;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class RoomApp {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
    	System.out.println("Enter Name, Email, Phone, Location, Rent, Sharing Type, Owner");
        RoomMates rm = new RoomMates(scan.nextLine(), scan.nextLine(), scan.nextLine(), scan.next(), scan.nextInt(), scan.next(), scan.next());
        
       System.out.println("Step 1");
        Configuration configure = new Configuration().configure("hibernate.cfg.xml");
        System.out.println("Step 2");
        SessionFactory factory = configure.buildSessionFactory();
        System.out.println("Step 3");
        Session session = factory.openSession();
        
        System.out.println("Step 4");
        Transaction transaction = session.beginTransaction();
        
        System.out.println("Step 5");
        session.persist(rm);
        
        System.out.println("Step 6");
        
        transaction.commit();
        
        System.out.println("Step 7");
        session.close();
        factory.close();
    }
}
