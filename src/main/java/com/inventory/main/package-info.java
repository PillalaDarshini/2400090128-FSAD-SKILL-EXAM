package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.yourpackage.entity.Product;
import com.yourpackage.util.HibernateUtil;

public class ProductDataLoader {

    // Method to insert sample products
    public static void loadSampleProducts(Session session) {

        Transaction transaction = null;

        try {
            // Begin transaction
            transaction = session.beginTransaction();

            // Insert sample products
            session.save(new Product("Laptop", 899.99, 15, "Electronics"));
            session.save(new Product("Mouse", 25.50, 50, "Electronics"));
            session.save(new Product("Keyboard", 45.00, 30, "Electronics"));
            session.save(new Product("Monitor", 299.99, 20, "Electronics"));
            session.save(new Product("Desk Chair", 150.00, 0, "Furniture"));
            session.save(new Product("Desk Lamp", 35.75, 25, "Furniture"));
            session.save(new Product("Notebook", 5.99, 100, "Stationery"));
            session.save(new Product("Pen Set", 12.50, 75, "Stationery"));

            // Commit transaction
            transaction.commit();

            System.out.println("✅ Sample products inserted successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println("❌ Error inserting products");
            e.printStackTrace();
        }
    }

    // Optional Main Method (Run Once to Insert Data)
    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        loadSampleProducts(session);

        session.close();
        factory.close();
    }
}
