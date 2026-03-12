package org.example;

import Model.Student;
import service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        service.addStudent(new Student(1, "Onkar", 21, "CSE", "Batch A"));
        service.addStudent(new Student(2, "Rahul", 22, "IT", "Batch B"));

        System.out.println(service.getAllStudents().size());
    }
}