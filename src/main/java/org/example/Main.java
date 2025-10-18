//package org.example;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.cfg.Configuration;
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//
//Student s1 = new Student();
//s1.setsName("tejj");
//s1.setRollNo(3);
//s1.setsAge(23);
//
//
//        Configuration cfg=new Configuration();
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session = sf.openSession();
//        session.persist(s1);
//        System.out.println(s1);
//
//        }
//    }


package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        Student student = new Student(1, "Tejas", 23);
        session.persist(student);

        session.getTransaction().commit();
        session.close();

        System.out.println("✅ Student record inserted successfully!");
    }
}
