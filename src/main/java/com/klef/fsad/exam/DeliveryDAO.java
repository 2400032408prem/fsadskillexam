package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class DeliveryDAO
{
  // ── INSERT ─────────────────────────────────────────────────────────────────
  // id is AUTO GENERATED — do NOT set id before calling insertDelivery()
  public void insertDelivery(Delivery delivery)
  {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      tx = session.beginTransaction();
      session.save(delivery);           // Hibernate sets id automatically
      tx.commit();
      System.out.println("Delivery Inserted Successfully --> " + delivery);
    }
    catch (Exception e)
    {
      if (tx != null) tx.rollback();
      System.err.println("Insert Failed: " + e.getMessage());
      e.printStackTrace();
    }
  }

  // ── DELETE BY ID (HQL with Positional Parameter) ───────────────────────────
  // Uses HQL:  DELETE FROM Delivery WHERE id = ?1
  public void deleteDeliveryById(int id)
  {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      tx = session.beginTransaction();

      String hql = "DELETE FROM Delivery WHERE id = ?1";
      Query query = session.createQuery(hql);
      query.setParameter(1, id);        // positional parameter binding

      int rowsAffected = query.executeUpdate();
      tx.commit();

      if (rowsAffected > 0)
        System.out.println("Delivery Deleted Successfully --> id=" + id
            + "  (rows affected: " + rowsAffected + ")");
      else
        System.out.println("No Delivery found with id: " + id);
    }
    catch (Exception e)
    {
      if (tx != null) tx.rollback();
      System.err.println("Delete Failed: " + e.getMessage());
      e.printStackTrace();
    }
  }

  // ── FIND BY ID ─────────────────────────────────────────────────────────────
  public Delivery getDeliveryById(int id)
  {
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      Delivery d = session.get(Delivery.class, id);
      if (d != null)
        System.out.println("Delivery Found --> " + d);
      else
        System.out.println("No Delivery found with id: " + id);
      return d;
    }
    catch (Exception e)
    {
      System.err.println("Fetch Failed: " + e.getMessage());
      return null;
    }
  }
}
