package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Payment.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        // Insert Record
        Transaction tx = session.beginTransaction();

        Payment p = new Payment();
        p.setId(101);
        p.setName("Ganesh");
        p.setDate("2026-03-13");
        p.setStatus("Completed");
        p.setAmount(5000);

        session.save(p);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        // Delete using HQL Named Parameter
        session.beginTransaction();

        Query q = session.createQuery("delete from Payment where id = :pid");
        q.setParameter("pid",101);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Deleted Rows = " + result);

        session.close();
        factory.close();
    }
}