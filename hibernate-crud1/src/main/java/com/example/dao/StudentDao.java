package com.example.dao;

import com.example.entity.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDao {

    // CREATE
    public void saveStudent(Student s) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(s);
            tx.commit();
        }
    }

    // READ
    public Student getStudent(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.get(Student.class, id);
        }
    }

    // UPDATE
    public void updateStudent(Student s) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(s);
            tx.commit();
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s != null) {
                session.delete(s);
            }
            tx.commit();
        }
    }
}
