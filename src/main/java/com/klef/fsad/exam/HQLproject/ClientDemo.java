package com.klef.fsad.exam.HQLproject;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;


public class ClientDemo 
{
    public static void main(String args[])
    {
    	ClientDemo demo = new ClientDemo();
    	demo.addTicket();
    	//demo.updateTicket();
    
    }
    public void addTicket()
    {
    	 Configuration cfg = new Configuration();
	     cfg.configure("hibernate.cfg.xml");
	          
	     SessionFactory sf = cfg.buildSessionFactory();
	          
	     Session session = sf.openSession();
	          
	     Ticket  ticket = new Ticket();   // Transient State
	     ticket.setName("ABC");
	     ticket.setDate("02-05-2026");
	     ticket.setStatus("active");
	     		
	          
	     Transaction t = session.beginTransaction();
	          
	     session.persist(ticket);    // Persistent State
	          
	     t.commit();
	          
	     System.out.println("Product Added Successfully");
	          
	     session.close();  // Detached State
	     sf.close();

    }
    
    public void updateTicket()
    {
    	Configuration cfg = new Configuration();
	     cfg.configure("hibernate.cfg.xml");
	          
	     SessionFactory sf = cfg.buildSessionFactory();
	          
	     Session session = sf.openSession();
	     
	     Transaction t = session.beginTransaction();
	     Scanner sc=new Scanner(System.in);
	     System.out.println("Enter Ticket ID:");
	     int tid = sc.nextInt();
	     System.out.println("Enter Ticket Name:");
	     String tname=sc.next();
	     System.out.println("Enter Ticket Status:");
	     String tstatus=sc.next();
	     
	     //updating product name&stock based on product id
	     
	     String hql = "update Ticket set name=?1,status=?2 where id=?3";
	     
	     MutationQuery qry=session.createMutationQuery(hql);
	     qry.setParameter(1,tname);
	     qry.setParameter(2,tstatus);
	     
	     
	     int n = qry.executeUpdate(); //n indicates number of records updated
	     
	     t.commit();
	     System.out.println(n+ "Ticket Udated Successfully");
	     
	     sc.close();
	     session.close();
	     sf.close();

    }

}
