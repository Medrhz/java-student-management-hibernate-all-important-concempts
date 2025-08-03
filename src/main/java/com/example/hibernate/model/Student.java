package com.example.hibernate.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Student entity class with Hibernate/JPA annotations
 * Demonstrates OneToOne relationship with Address and ManyToMany with Course
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // OneToOne relationship with Address
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Address address;

    // ManyToMany relationship with Course
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(name = "student_courses",
               joinColumns = @JoinColumn(name = "student_id"),
               inverseJoinColumns = @JoinColumn(name = "course_id"))
    private Set<Course> courses = new HashSet<>();

    // Default constructor (required by Hibernate)
    public Student() {
    }

    // Constructor without ID (for new students)
    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Constructor with ID (for existing students)
    public Student(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
        if (address != null) {
            address.setStudent(this);
        }
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    // Helper methods for managing bidirectional relationships

    /**
     * Add a course to this student
     * @param course Course to add
     */
    public void addCourse(Course course) {
        this.courses.add(course);
        course.getStudents().add(this);
    }

    /**
     * Remove a course from this student
     * @param course Course to remove
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.getStudents().remove(this);
    }

    /**
     * Remove all courses from this student
     */
    public void removeAllCourses() {
        for (Course course : new HashSet<>(courses)) {
            removeCourse(course);
        }
    }

    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", email='" + email + '\'' +
               ", address=" + (address != null ? address.getStreet() + ", " + address.getCity() : "null") +
               ", coursesCount=" + courses.size() +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id != null && id.equals(student.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}

