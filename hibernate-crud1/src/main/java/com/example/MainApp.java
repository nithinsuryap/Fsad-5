package com.example;

import com.example.dao.StudentDao;
import com.example.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDao dao = new StudentDao();

        // CREATE
        Student s1 = new Student("RAMA", "Hyderabad");
        dao.saveStudent(s1);

        // READ
        Student s2 = dao.getStudent(s1.getId());
        if (s2 != null) {
            System.out.println("Student Found: " + s2.getName());
        }

        // UPDATE
        s2.setCity("Vijayawada");
        dao.updateStudent(s2);

        // DELETE
        dao.deleteStudent(s1.getId());

        System.out.println("CRUD Completed Successfully");
    }
}
