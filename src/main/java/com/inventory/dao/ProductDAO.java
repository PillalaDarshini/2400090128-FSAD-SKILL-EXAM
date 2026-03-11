package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // STEP 3A.1 - Sort Products by Price (Ascending)
    public static void sortProductsByPriceAscending(Session session) {

        try {
            String hql = "FROM Product p ORDER BY p.price ASC";

            Query<Product> query = session.createQuery(hql, Product.class);

            List<Product> products = query.list();

            System.out.println("\n=== Products Sorted by Price (Ascending) ===");

            for (Product product : products) {
                System.out.println(product);
            }

        } catch (Exception e) {
            System.out.println("Error while sorting products by price (Ascending)");
            e.printStackTrace();
        }
    }

    // Optional Main Method (For Testing)
    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        sortProductsByPriceAscending(session);

        session.close();
        factory.close();
    }
}
