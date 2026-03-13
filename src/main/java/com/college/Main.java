package com.college;

import com.college.config.AppConfig;
import com.college.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== USING JAVA-BASED CONFIGURATION ===");
        ApplicationContext javaContext = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student1 = javaContext.getBean(Student.class);
        System.out.println(student1);
        ((AnnotationConfigApplicationContext) javaContext).close();
        
        System.out.println("\n=== USING XML-BASED CONFIGURATION ===");
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student student2 = xmlContext.getBean(Student.class);
        System.out.println(student2);
        ((ClassPathXmlApplicationContext) xmlContext).close();
    }
}
