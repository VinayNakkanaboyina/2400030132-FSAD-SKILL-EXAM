package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;
public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Records using Persistent Object
        Booking b1 = new Booking("Dheeraj","2026-03-15","Confirmed","Hyderabad");
        Booking b2 = new Booking("Rahul","2026-03-18","Pending","Bangalore");

        session.save(b1);
        session.save(b2);

        tx.commit();

        // HQL Query to View All Records
        Query<Booking> query = session.createQuery("from Booking", Booking.class);

        List<Booking> list = query.list();

        System.out.println("Booking Records");

        for(Booking b : list)
        {
            System.out.println(
                    b.getId()+" "+
                    b.getName()+" "+
                    b.getDate()+" "+
                    b.getStatus()+" "+
                    b.getLocation()
            );
        }

        session.close();
        sf.close();
    }
}