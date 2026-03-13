package com.college;

import com.college.config.AppConfig;
import com.college.model.Student;
import com.college.model.StudentConstructorAutowired;
import com.college.model.StudentSetterAutowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainDemo {
    public static void main(String[] args) {
        
        System.out.println("========================================");
        System.out.println("SPRING AUTOWIRING DEMO");
        System.out.println("========================================\n");
        
        System.out.println("=== USING JAVA-BASED CONFIGURATION (@Configuration + @ComponentScan) ===\n");
        ApplicationContext javaContext = new AnnotationConfigApplicationContext(AppConfig.class);
        
        System.out.println("1. Field-Based Autowiring:");
        Student student1 = javaContext.getBean(Student.class);
        System.out.println(student1);
        
        System.out.println("\n2. Constructor-Based Autowiring:");
        StudentConstructorAutowired student2 = javaContext.getBean(StudentConstructorAutowired.class);
        System.out.println(student2);
        
        System.out.println("\n3. Setter-Based Autowiring:");
        StudentSetterAutowired student3 = javaContext.getBean(StudentSetterAutowired.class);
        System.out.println(student3);
        
        ((AnnotationConfigApplicationContext) javaContext).close();
        
        System.out.println("\n========================================");
        System.out.println("=== USING XML-BASED CONFIGURATION ===\n");
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        System.out.println("Field-Based Autowiring (XML Config):");
        Student student4 = xmlContext.getBean(Student.class);
        System.out.println(student4);
        
        ((ClassPathXmlApplicationContext) xmlContext).close();
        
        System.out.println("\n========================================");
        System.out.println("DEMO COMPLETED SUCCESSFULLY");
        System.out.println("========================================");
    }
}
