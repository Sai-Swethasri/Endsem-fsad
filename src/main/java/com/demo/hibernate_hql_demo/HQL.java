package com.demo.hibernate_hql_demo;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HQL {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Movie m1 = new Movie(1, "RRR", LocalDate.of(2022, 3, 25), "Hit");
        session.save(m1);

        tx.commit();
        System.out.println("Inserted");

        Transaction tx2 = session.beginTransaction();

        Query query = session.createQuery(
            "update Movie set name=:name, status=:status where id=:id"
        );

        query.setParameter("name", "Pushpa 2");
        query.setParameter("status", "Blockbuster");
        query.setParameter("id", 1);

        query.executeUpdate();

        tx2.commit();

        System.out.println("Updated");

        session.close();
        factory.close();
    }
}
