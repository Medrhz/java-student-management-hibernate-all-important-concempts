package com.example.hibernate.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hibernate utility class for managing SessionFactory
 * Provides methods to get SessionFactory and shutdown Hibernate
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    /**
     * Get the SessionFactory instance
     * @return SessionFactory instance
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Create Configuration object and configure it from hibernate.cfg.xml
                Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
                
                // Build SessionFactory
                sessionFactory = configuration.buildSessionFactory();
                
                System.out.println("Hibernate SessionFactory created successfully.");
                
            } catch (Exception e) {
                System.err.println("Error creating SessionFactory: " + e.getMessage());
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    /**
     * Shutdown Hibernate and close SessionFactory
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            try {
                sessionFactory.close();
                System.out.println("Hibernate SessionFactory closed successfully.");
            } catch (Exception e) {
                System.err.println("Error closing SessionFactory: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Test Hibernate configuration
     * @return true if configuration is valid, false otherwise
     */
    public static boolean testConfiguration() {
        try {
            SessionFactory factory = getSessionFactory();
            if (factory != null && !factory.isClosed()) {
                System.out.println("Hibernate configuration test successful!");
                return true;
            }
        } catch (Exception e) {
            System.err.println("Hibernate configuration test failed: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}

