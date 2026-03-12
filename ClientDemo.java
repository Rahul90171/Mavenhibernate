package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
  public static void main(String[] args)
  {
    SessionFactory sf = new Configuration().configure().buildSessionFactory();
    Session session = sf.openSession();
    Transaction tx = session.beginTransaction();

    Payment p = new Payment(1,"Rahul",new Date(),"SUCCESS",5000);
    session.save(p);

    tx.commit();
    System.out.println("Record Inserted");

    session.beginTransaction();

    Query q = session.createQuery("delete from Payment where id=:pid");
    q.setParameter("pid",1);

    int n = q.executeUpdate();

    session.getTransaction().commit();

    System.out.println("Deleted Records = "+n);

    session.close();
    sf.close();
  }
}
