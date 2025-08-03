package com.example.hibernate.dao;

import com.example.hibernate.model.Student;
import com.example.hibernate.model.Course;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Data Access Object for Student entity using Hibernate
 * Handles all database operations related to students
 */
public class StudentDAO {

    /**
     * Save a new student to the database
     * @param student Student object to save
     * @return true if save was successful, false otherwise
     */
    public boolean saveStudent(Student student) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Save the student object
            session.save(student);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Student saved successfully: " + student.getName() + " (ID: " + student.getId() + ")");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error saving student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get a student by ID
     * @param id Student ID
     * @return Student object or null if not found
     */
    public Student getStudentById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Student.class, id);
        } catch (Exception e) {
            System.err.println("Error getting student by ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get all students from the database
     * @return List of all students
     */
    @SuppressWarnings("unchecked")
    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL (Hibernate Query Language)
            Query<Student> query = session.createQuery("FROM Student", Student.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting all students: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Update an existing student
     * @param student Student object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateStudent(Student student) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Update the student object
            session.update(student);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Student updated successfully: " + student.getName());
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a student by ID
     * @param id Student ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteStudent(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get the student object
            Student student = session.get(Student.class, id);
            if (student != null) {
                // Remove all course associations before deleting
                student.removeAllCourses();
                
                // Delete the student object
                session.delete(student);
                
                System.out.println("Student deleted successfully: " + student.getName());
            } else {
                System.out.println("Student with ID " + id + " not found.");
                return false;
            }
            
            // Commit transaction
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get students by name (partial match)
     * @param name Name to search for
     * @return List of students matching the name
     */
    @SuppressWarnings("unchecked")
    public List<Student> getStudentsByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Student> query = session.createQuery("FROM Student s WHERE s.name LIKE :name", Student.class);
            query.setParameter("name", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting students by name: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get student by email
     * @param email Email to search for
     * @return Student object or null if not found
     */
    public Student getStudentByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Student> query = session.createQuery("FROM Student s WHERE s.email = :email", Student.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting student by email: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Enroll a student in a course
     * @param studentId Student ID
     * @param courseId Course ID
     * @return true if enrollment was successful, false otherwise
     */
    public boolean enrollStudentInCourse(Long studentId, Long courseId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get student and course objects
            Student student = session.get(Student.class, studentId);
            Course course = session.get(Course.class, courseId);
            
            if (student == null) {
                System.out.println("Student with ID " + studentId + " not found.");
                return false;
            }
            
            if (course == null) {
                System.out.println("Course with ID " + courseId + " not found.");
                return false;
            }
            
            // Check if student is already enrolled in the course
            if (student.getCourses().contains(course)) {
                System.out.println("Student " + student.getName() + " is already enrolled in course " + course.getTitle());
                return false;
            }
            
            // Add course to student (bidirectional relationship)
            student.addCourse(course);
            
            // Update the student (cascade will handle the relationship)
            session.update(student);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Student " + student.getName() + " enrolled in course " + course.getTitle() + " successfully.");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error enrolling student in course: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Remove a student from a course
     * @param studentId Student ID
     * @param courseId Course ID
     * @return true if removal was successful, false otherwise
     */
    public boolean removeStudentFromCourse(Long studentId, Long courseId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get student and course objects
            Student student = session.get(Student.class, studentId);
            Course course = session.get(Course.class, courseId);
            
            if (student == null) {
                System.out.println("Student with ID " + studentId + " not found.");
                return false;
            }
            
            if (course == null) {
                System.out.println("Course with ID " + courseId + " not found.");
                return false;
            }
            
            // Check if student is enrolled in the course
            if (!student.getCourses().contains(course)) {
                System.out.println("Student " + student.getName() + " is not enrolled in course " + course.getTitle());
                return false;
            }
            
            // Remove course from student (bidirectional relationship)
            student.removeCourse(course);
            
            // Update the student
            session.update(student);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Student " + student.getName() + " removed from course " + course.getTitle() + " successfully.");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error removing student from course: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get students enrolled in a specific course
     * @param courseId Course ID
     * @return List of students enrolled in the course
     */
    @SuppressWarnings("unchecked")
    public List<Student> getStudentsInCourse(Long courseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with JOIN
            Query<Student> query = session.createQuery(
                "SELECT s FROM Student s JOIN s.courses c WHERE c.id = :courseId", Student.class);
            query.setParameter("courseId", courseId);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting students in course: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get count of students
     * @return Number of students in the database
     */
    public Long getStudentCount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(s) FROM Student s", Long.class);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting student count: " + e.getMessage());
            e.printStackTrace();
            return 0L;
        }
    }
}

