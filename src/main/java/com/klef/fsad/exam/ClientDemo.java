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
      cfg.configure("hibernate.cfg.xml");
      cfg.addAnnotatedClass(Movie.class);

      SessionFactory factory = cfg.buildSessionFactory();
      Session session = factory.openSession();
      Transaction tx = session.beginTransaction();

      // Insert Record
      Movie m = new Movie(1,"RRR","2022","Released",250);
      session.persist(m);

      tx.commit();

      System.out.println("Movie Inserted");

      // HQL Update
      session.beginTransaction();

      String hql = "update Movie set name=?1, status=?2 where id=?3";
      Query q = session.createQuery(hql);
      q.setParameter(1,"Pushpa");
      q.setParameter(2,"Super Hit");
      q.setParameter(3,1);

      int n = q.executeUpdate();

      session.getTransaction().commit();

      System.out.println("Records Updated = "+n);

      session.close();
      factory.close();
   }
}
