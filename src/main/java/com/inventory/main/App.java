package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.dao.ProductDAO;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        // Step 1: Create SessionFactory
        SessionFactory factory = HibernateUtil.getSessionFactory();

        // Step 2: Open Session
        Session session = factory.openSession();

        try {

            // 🔹 STEP 2: Insert Sample Data (Run ONLY once)
            // Uncomment below line first time only
            // ProductDataLoader.loadSampleProducts(session);

            // 🔹 STEP 3A: Sort by Price (Ascending)
            ProductDAO.sortProductsByPriceAscending(session);

            // 🔹 STEP 3B: Sort by Price (Descending)
            ProductDAO.sortProductsByPriceDescending(session);

            // 🔹 STEP 3C: Sort by Quantity (Highest First)
            ProductDAO.sortProductsByQuantityDescending(session);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            // Step 4: Close Session
            session.close();

            // Step 5: Close Factory
            factory.close();
        }

        System.out.println("\nApplication Finished Successfully!");
    }
}
