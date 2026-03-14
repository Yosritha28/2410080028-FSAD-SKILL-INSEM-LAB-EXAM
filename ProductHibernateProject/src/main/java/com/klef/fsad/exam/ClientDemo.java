package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
 public static void main(String[] args)
 {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  Product p = new Product();
  p.setName("Laptop");
  p.setDescription("Dell Laptop");
  p.setDate(new Date());
  p.setStatus("Available");
  p.setPrice(65000);

  session.save(p);
  System.out.println("Product Inserted Successfully");

  tx.commit();
  session.close();

  Session session2 = HibernateUtil.getSessionFactory().openSession();
  Transaction tx2 = session2.beginTransaction();

  Product pr = session2.get(Product.class, 1);

  if(pr != null)
  {
   pr.setName("Gaming Laptop");
   pr.setStatus("Updated");

   session2.update(pr);

   System.out.println("Product Updated Successfully");
  }

  tx2.commit();
  session2.close();
 }
}
