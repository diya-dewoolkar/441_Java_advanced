
package com.tka;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.tka.pojo.Student;
import com.tka.util.hibernateUtil;

public class main {

    public static void main(String[] args) {

        Session session = hibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Student s = new Student("Nikhil", 21);

        session.persist(s);

        tx.commit();

        session.close();

        System.out.println("Student inserted successfully!");
    }
}
