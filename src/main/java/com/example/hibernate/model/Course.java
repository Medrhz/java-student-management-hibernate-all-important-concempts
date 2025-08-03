package com.example.hibernate.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Course entity class with Hibernate/JPA annotations
 * Demonstrates ManyToMany relationship with Student
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    // ManyToMany relationship with Student (inverse side)
    @ManyToMany(mappedBy = "courses", fetch = FetchType.EAGER)
    private Set<Student> students = new HashSet<>();

    // Default constructor (required by Hibernate)
    public Course() {
    }

    // Constructor without ID (for new courses)
    public Course(String title, String code) {
        this.title = title;
        this.code = code;
    }

    // Constructor with ID (for existing courses)
    public Course(Long id, String title, String code) {
        this.id = id;
        this.title = title;
        this.code = code;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    // Helper methods for managing bidirectional relationships

    /**
     * Add a student to this course
     * @param student Student to add
     */
    public void addStudent(Student student) {
        this.students.add(student);
        student.getCourses().add(this);
    }

    /**
     * Remove a student from this course
     * @param student Student to remove
     */
    public void removeStudent(Student student) {
        this.students.remove(student);
        student.getCourses().remove(this);
    }

    /**
     * Remove all students from this course
     */
    public void removeAllStudents() {
        for (Student student : new HashSet<>(students)) {
            removeStudent(student);
        }
    }

    @Override
    public String toString() {
        return "Course{" +
               "id=" + id +
               ", title='" + title + '\'' +
               ", code='" + code + '\'' +
               ", studentsCount=" + students.size() +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return id != null && id.equals(course.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}

