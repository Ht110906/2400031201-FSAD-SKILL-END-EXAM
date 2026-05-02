package com.klef.fsad.exam;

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

        // ✅ INSERT (fixed constructor with all fields)
        Restaurant r = new Restaurant(
                "Paradise",
                new Date(),
                "Open",
                "Hyderabad",
                "Biryani",
                4.5,
                9876543210L
        );

        session.save(r);
        System.out.println("Inserted Successfully");

        // ✅ UPDATE using HQL Named Parameters
        String hql = "UPDATE Restaurant SET name = :name, status = :status, rating = :rating WHERE id = :id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "Updated Restaurant");
        query.setParameter("status", "Closed");
        query.setParameter("rating", 4.8);
        query.setParameter("id", r.getId());

        int rows = query.executeUpdate();

        System.out.println("Rows Updated: " + rows);

        tx.commit();
        session.close();
    }
}