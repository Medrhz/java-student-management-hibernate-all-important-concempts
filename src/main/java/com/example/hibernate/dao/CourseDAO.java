package com.example.hibernate.dao;

import com.example.hibernate.model.Course;
import com.example.hibernate.model.Student;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Data Access Object for Course entity using Hibernate
 * Handles all database operations related to courses
 */
public class CourseDAO {

    /**
     * Save a new course to the database
     * @param course Course object to save
     * @return true if save was successful, false otherwise
     */
    public boolean saveCourse(Course course) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Save the course object
            session.save(course);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Course saved successfully: " + course.getTitle() + " (ID: " + course.getId() + ")");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error saving course: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get a course by ID
     * @param id Course ID
     * @return Course object or null if not found
     */
    public Course getCourseById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Course.class, id);
        } catch (Exception e) {
            System.err.println("Error getting course by ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get all courses from the database
     * @return List of all courses
     */
    @SuppressWarnings("unchecked")
    public List<Course> getAllCourses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL (Hibernate Query Language)
            Query<Course> query = session.createQuery("FROM Course", Course.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting all courses: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Update an existing course
     * @param course Course object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateCourse(Course course) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Update the course object
            session.update(course);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Course updated successfully: " + course.getTitle());
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating course: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a course by ID
     * @param id Course ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteCourse(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get the course object
            Course course = session.get(Course.class, id);
            if (course != null) {
                // Remove all student associations before deleting
                course.removeAllStudents();
                
                // Delete the course object
                session.delete(course);
                
                System.out.println("Course deleted successfully: " + course.getTitle());
            } else {
                System.out.println("Course with ID " + id + " not found.");
                return false;
            }
            
            // Commit transaction
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting course: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get courses by title (partial match)
     * @param title Title to search for
     * @return List of courses matching the title
     */
    @SuppressWarnings("unchecked")
    public List<Course> getCoursesByTitle(String title) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Course> query = session.createQuery("FROM Course c WHERE c.title LIKE :title", Course.class);
            query.setParameter("title", "%" + title + "%");
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting courses by title: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get course by code
     * @param code Course code to search for
     * @return Course object or null if not found
     */
    public Course getCourseByCode(String code) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Course> query = session.createQuery("FROM Course c WHERE c.code = :code", Course.class);
            query.setParameter("code", code);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting course by code: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get courses that a specific student is enrolled in
     * @param studentId Student ID
     * @return List of courses the student is enrolled in
     */
    @SuppressWarnings("unchecked")
    public List<Course> getCoursesForStudent(Long studentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with JOIN
            Query<Course> query = session.createQuery(
                "SELECT c FROM Course c JOIN c.students s WHERE s.id = :studentId", Course.class);
            query.setParameter("studentId", studentId);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting courses for student: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get courses with no enrolled students
     * @return List of courses with no students
     */
    @SuppressWarnings("unchecked")
    public List<Course> getCoursesWithNoStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with LEFT JOIN and IS EMPTY
            Query<Course> query = session.createQuery("FROM Course c WHERE c.students IS EMPTY", Course.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting courses with no students: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get count of courses
     * @return Number of courses in the database
     */
    public Long getCourseCount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(c) FROM Course c", Long.class);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting course count: " + e.getMessage());
            e.printStackTrace();
            return 0L;
        }
    }

    /**
     * Get count of students enrolled in a specific course
     * @param courseId Course ID
     * @return Number of students enrolled in the course
     */
    public Long getStudentCountInCourse(Long courseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(s) FROM Student s JOIN s.courses c WHERE c.id = :courseId", Long.class);
            query.setParameter("courseId", courseId);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting student count in course: " + e.getMessage());
            e.printStackTrace();
            return 0L;
        }
    }
}

