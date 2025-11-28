package org.example;



import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        Student s1=new Student();
//        s1.setsName("anvit");
//        s1.setRollNo(3150);
//        s1.setsAge(27);

        //Student s2=null;
        SessionFactory sf= new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory();              //cfg.buildSessionFactory();

        Session session=sf.openSession();

        s1=session.get(Student.class,3142);

        Transaction transaction= session.beginTransaction(); //not used for fetching the data

       // session.persist(s1);
          //  s2=session.get(Student.class,3144);
      //  session.merge(s1); //for update and save new data

        session.remove(s1);
        transaction.commit();
        session.close();
        sf.close();

        System.out.println(s1);


    }
}