package com.klef.fsad.endlab1;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Restaurant r = new Restaurant("KFC", new Date(), "Open", "Guntur", 4.2);
        session.save(r);

        System.out.println("Record Inserted Successfully!");

        tx.commit();
        session.close();

        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        String hql = "update Restaurant set name = :name, status = :status where id = :id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "KFC Updated");
        query.setParameter("status", "Closed");
        query.setParameter("id", r.getId());

        int result = query.executeUpdate();

        System.out.println("Rows Updated: " + result);

        tx.commit();
        session.close();
    }
}