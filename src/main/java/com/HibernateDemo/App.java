package com.HibernateDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.HibernateDemo.entities.Course;
import com.HibernateDemo.entities.Student;
import com.HibernateDemo.entities.Teacher;
import com.HibernateDemo.util.hibernateUtil;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        // create student object
        Student std = new Student();
       
        std.setName("rahul");
        std.setAbout("i am Spring Boot developer");
        std.setActive(true);
        std.setCollage("Birendra campus");
        std.setPhone(123456789);
        std.setFatherName("father");
        
        Teacher teacher = new Teacher();
         teacher.setName("pradeep");
         teacher.setAddress("Rabale");
         teacher.setEmail("pradeep@gmail.com");
         teacher.setPhone("9316128668");
         
         
        Course course = new Course();
        course.setC_name("Spring Boot");
        course.setCourse(std);
           
        SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession(); 
        
        Transaction transaction = null;
        try {
        	transaction = session.beginTransaction();
        	session.persist(std); /// insert data into table
//        	session.persist(teacher);
//        	session.persist(course);
        	transaction.commit();
        	
        	 System.out.println("Course Save Successfully");
        	
        }catch (Exception e){
        	if(transaction != null) {
        		transaction.rollback();
        	}
        	 e.printStackTrace();
        	
        }finally {
        	session.close();
        }
    }
} 
