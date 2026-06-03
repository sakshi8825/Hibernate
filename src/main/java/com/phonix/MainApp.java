package com.phonix;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class MainApp {
	public static void main(String[] args)
	{
		Car c1= new Car(1,"Ferrari",1000000,"red",new CustomDate(12,12,2012));
		/*
		 * Configuration cfg=new Configuration(); cfg.configure("config.xml");
		 * SessionFactory factory=cfg.buildSessionFactory(); Session session =
		 * factory.openSession();
		 */		
		
		Session ses=new Configuration().configure("config.xml").buildSessionFactory().openSession();
		Transaction tr=ses.beginTransaction();
		
		ses.persist(c1);
		
		tr.commit();
		ses.close();
		
		}

}
