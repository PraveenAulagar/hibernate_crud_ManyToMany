package com.pa.hibernate_ManyToMany;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.internal.build.AllowSysOut;
import org.hibernate.resource.transaction.internal.SynchronizationRegistryStandardImpl;

import com.mysql.cj.Query;
import com.pa.entities.Course;
import com.pa.entities.Student;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg= new Configuration();
        cfg.configure("/com/pa/config/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session= sessionFactory.openSession();
        Transaction transaction= session.getTransaction();
        
//        Course course= new Course();
//        course.setCourseName("sql");
//        course.setFees(5000);
//        
//        Course course1= new Course();
//        course1.setCourseName("java");
//        course1.setFees(10000);
//        
//        Course course2= new Course();
//        course2.setCourseName("advance_java");
//        course2.setFees(15000);
//        
//        Course course3= new Course();
//        course3.setCourseName("java_script");
//        course3.setFees(6000);
//        
//        
//     
//        Student  student = new Student();
//        student.setStdName("praveen");
//        student.setAdmDate(LocalDate.of(2025, 10, 25));
//        student.getCourses().add(course);
//        student.getCourses().add(course1);
//        student.getCourses().add(course3);
//        student.getCourses().add(course2);
//        
//        Student student1= new Student();
//        student1.setStdName("naveen");
//        student1.setAdmDate(LocalDate.of(2022, 3, 1));
//        student1.getCourses().add(course);
//        student1.getCourses().add(course1);
//        student1.getCourses().add(course2);
//        
//        Student student2= new Student();
//        student2.setStdName("durgesh");
//        student2.setAdmDate(LocalDate.of(2026, 1, 26));
//        student2.getCourses().add(course);
//        
//        try {
//        	  transaction.begin();
//              session.save(student);
//              session.save(student1);
//              session.save(student2);
//              transaction.commit();
//              System.out.println("Student saved succesfully");
//			
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Student not saved due to some error");
//		}
        
        //update operation
//        try {
//			Student dbStudent= session.get(Student.class, 3001);
//			
//			if(dbStudent!=null)
//			{
//				dbStudent.setStdName("pravin");
//				transaction.begin();
//				session.update(dbStudent);
//				transaction.commit();
//				System.out.println("student updated succesfully");
//			}
//			else
//			{
//				System.out.println("student ID not found");
//			}
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("student not updated due to some error");
//		}
//        
        
        //select query
        
        try {
			Student dbStudent= session.get(Student.class, 3002);
			
			if(dbStudent!=null)
			{
				
				System.out.println(dbStudent);
				System.out.println("Student ID : "+dbStudent.getStdId());
				System.out.println("Student Name : "+dbStudent.getStdName());
				System.out.println("Student Date of Admission : "+dbStudent.getAdmDate());
				System.out.println("Student Course : "+dbStudent.getCourses());
				System.out.println("student fetched succesfully");
			}
			else
			{
				System.out.println("student ID not found");
			}
		} catch (Exception e) {
			transaction.rollback();
			e.printStackTrace();
			System.out.println("student not fetched due to some error");
		}
        
     }
}
