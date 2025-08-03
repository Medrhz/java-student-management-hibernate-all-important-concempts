package com.example.hibernate.dao;

import com.example.hibernate.model.Address;
import com.example.hibernate.model.Student;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Data Access Object for Address entity using Hibernate
 * Handles all database operations related to addresses
 */
public class AddressDAO {

    /**
     * Save a new address to the database
     * @param address Address object to save
     * @return true if save was successful, false otherwise
     */
    public boolean saveAddress(Address address) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Save the address object
            session.save(address);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Address saved successfully (ID: " + address.getId() + ")");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error saving address: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get an address by ID
     * @param id Address ID
     * @return Address object or null if not found
     */
    public Address getAddressById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Address.class, id);
        } catch (Exception e) {
            System.err.println("Error getting address by ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get all addresses from the database
     * @return List of all addresses
     */
    @SuppressWarnings("unchecked")
    public List<Address> getAllAddresses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL (Hibernate Query Language)
            Query<Address> query = session.createQuery("FROM Address", Address.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting all addresses: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Update an existing address
     * @param address Address object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateAddress(Address address) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Update the address object
            session.update(address);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Address updated successfully.");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating address: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete an address by ID
     * @param id Address ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteAddress(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get the address object
            Address address = session.get(Address.class, id);
            if (address != null) {
                // Delete the address object
                session.delete(address);
                
                System.out.println("Address deleted successfully.");
            } else {
                System.out.println("Address with ID " + id + " not found.");
                return false;
            }
            
            // Commit transaction
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting address: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get address by student ID
     * @param studentId Student ID
     * @return Address object or null if not found
     */
    public Address getAddressByStudentId(Long studentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Address> query = session.createQuery("FROM Address a WHERE a.student.id = :studentId", Address.class);
            query.setParameter("studentId", studentId);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting address by student ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get addresses by city
     * @param city City name to search for
     * @return List of addresses in the specified city
     */
    @SuppressWarnings("unchecked")
    public List<Address> getAddressesByCity(String city) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Address> query = session.createQuery("FROM Address a WHERE a.city = :city", Address.class);
            query.setParameter("city", city);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting addresses by city: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get addresses by zip code
     * @param zipCode Zip code to search for
     * @return List of addresses with the specified zip code
     */
    @SuppressWarnings("unchecked")
    public List<Address> getAddressesByZipCode(String zipCode) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using HQL with parameter
            Query<Address> query = session.createQuery("FROM Address a WHERE a.zipCode = :zipCode", Address.class);
            query.setParameter("zipCode", zipCode);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error getting addresses by zip code: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Add address to an existing student
     * @param studentId Student ID
     * @param address Address object to add
     * @return true if addition was successful, false otherwise
     */
    public boolean addAddressToStudent(Long studentId, Address address) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Start a transaction
            transaction = session.beginTransaction();
            
            // Get the student object
            Student student = session.get(Student.class, studentId);
            if (student == null) {
                System.out.println("Student with ID " + studentId + " not found.");
                return false;
            }
            
            // Check if student already has an address
            if (student.getAddress() != null) {
                System.out.println("Student " + student.getName() + " already has an address.");
                return false;
            }
            
            // Set the student for the address
            address.setStudent(student);
            
            // Set the address for the student
            student.setAddress(address);
            
            // Save the address (cascade will handle the relationship)
            session.save(address);
            
            // Commit transaction
            transaction.commit();
            
            System.out.println("Address added to student " + student.getName() + " successfully.");
            return true;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error adding address to student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get count of addresses
     * @return Number of addresses in the database
     */
    public Long getAddressCount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(a) FROM Address a", Long.class);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error getting address count: " + e.getMessage());
            e.printStackTrace();
            return 0L;
        }
    }
}

