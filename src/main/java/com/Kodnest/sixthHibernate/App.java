package com.Kodnest.sixthHibernate;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {

		KodnestStudent kodnestStudent = new KodnestStudent("Ganeswar", "ganeswar@gmail.com", "89887987");

		Course course1 = new Course("Java");
		Course course2 = new Course("SQL");
		Course course3 = new Course("DSA");

		course1.setKodnestStudent(kodnestStudent);
		course2.setKodnestStudent(kodnestStudent);
		course3.setKodnestStudent(kodnestStudent);

		List<Course> courseList = new ArrayList<Course>();
		courseList.add(course1);
		courseList.add(course2);
		courseList.add(course3);

		kodnestStudent.setCourses(courseList);

		// hibernate
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();

		Transaction tx = session.beginTransaction();

		session.persist(kodnestStudent); // CASCADE saves courses

		tx.commit();
		session.close();
		factory.close();

		System.out.println("Data saved successfully");
	}
}