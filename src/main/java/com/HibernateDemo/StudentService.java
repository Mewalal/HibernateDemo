package com.HibernateDemo;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.HibernateDemo.entities.Student;
import com.HibernateDemo.util.hibernateUtil;


public class StudentService {
	 private SessionFactory sessionFactory= hibernateUtil.getSessionFactory();
     
	  // save data
	 public void saveStudent(Student student) {
    	 try(Session session = sessionFactory.openSession()) {
    		  Transaction begintransaction = session.beginTransaction();
    		  
    		  session.persist(student);
    		  begintransaction.commit();
    		  
    	  }catch (Exception e){
    		  e.printStackTrace(); 
    	  }
     }
	  //get by id
	 public Student getById(long studentId) {
		try(Session session = sessionFactory.openSession()){
			Student student = session.get(Student.class, studentId);
			return student;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	 }
	 // Update data
	 public Student updateStudent(long studentId, Student std) {
		 try(Session session = sessionFactory.openSession()){
			 Transaction beginTransaction = session.beginTransaction();
			 Student oldStudent = session.get(Student.class, studentId);
			 
			 if(oldStudent != null) {
				 oldStudent.setName(std.getName());
				 oldStudent.setFatherName(std.getFatherName());
				 
				 oldStudent =session.merge(oldStudent);
			 }
			 beginTransaction.commit();
			 return oldStudent;
			 
		 }catch(Exception e) {
			 e.printStackTrace();
		 }
		 return null;
	 }
	 // delete student
	 public void deleteStudent(long studentId) {
		 try(Session session = sessionFactory.openSession()){
			 Transaction beginTransaction = session.beginTransaction();
			 Student student = session.get(Student.class, studentId);
			 if(student != null) {
				 session.remove(student);
			 }
			 beginTransaction.commit();
		 }
	 }
	 // HQL[JPA]--> NATIVE QUERY
	 //DATABASE INDEPENDENT
	 //GET ALL STUDENT USING HQL
	 public List<Student> getAllStudentHQL(){
		 try(Session session = sessionFactory.openSession()){
			 String getHQL ="FROM Student";
			 Query<Student> query =session.createQuery(getHQL,Student.class);
			 return query.list();
		 }
	 }
	 
	 //get Student by name
	 public Student getStudentByNameHQl(String name) {
		 try(Session session = sessionFactory.openSession()){
			 String getNameHql ="FROM Student WHERE name= :studentName";
			 Query<Student> query = session.createQuery(getNameHql, Student.class);
			 query.setParameter("studentName", name);
			 return query.uniqueResult();			 
		 }
		 
	 }
	 
	 // Criteria APi//////
	 
	 
	 
     
}
