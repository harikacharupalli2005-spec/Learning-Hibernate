package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main{
    public static void main(String[] args) {
        SessionFactory factory=new Configuration() .configure().buildSessionFactory();
        Session session=factory.openSession();
        Students st=new Students("D",99);
        session.beginTransaction();
        session.persist(st);
        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}