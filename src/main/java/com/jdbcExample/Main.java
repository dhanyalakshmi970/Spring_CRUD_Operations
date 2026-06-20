package com.jdbcExample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService studentService =container.getBean(StudentService.class);
        System.out.println("insert");
        studentService.registerStudentDAO(new Student(40,"ki"));System.out.println();
        System.out.println("read");
      List<Student> li=studentService.getAllStudents();
      for(Student s:li){
          System.out.println(s.getId());
          System.out.println(s.getName());

      }

        System.out.println("update");
        studentService.updateStudent(new Student(5,"rahul"));
        System.out.println();
        System.out.println("read after update");
        li=studentService.getAllStudents();
        for(Student s:li){
            System.out.println(s.getId());
            System.out.println(s.getName());

        }        System.out.println("delete ");
        studentService.deleteStudent(102);System.out.println();
        System.out.println("read after delete:");
        li=studentService.getAllStudents();
        for(Student s:li){
            System.out.println(s.getId());
            System.out.println(s.getName());

        }

    }
}