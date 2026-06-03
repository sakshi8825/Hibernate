package com.phonix;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainForRetrieve {

	public static void main(String[] args) {
		Session ses=new Configuration().configure("config.xml").buildSessionFactory().openSession();
		Car object=ses.getReference(Car.class,1);

		Transaction tr=ses.beginTransaction();
		System.out.println(object.getCompany());
		ses.remove(object);
		tr.commit();
		ses.close();
		}

}
