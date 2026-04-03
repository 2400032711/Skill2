package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 1. INSERT
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mobile", "Smartphone", 20000, 25);

        session.save(p1);
        session.save(p2);

        // 2. READ
        Product product = session.get(Product.class, 1);
        System.out.println("Product Name: " + product.getName());

        // 3. UPDATE
        product.setPrice(70000);
        session.update(product);

        // 4. DELETE
        Product deleteProduct = session.get(Product.class, 2);
        if (deleteProduct != null) {
            session.delete(deleteProduct);
        }

        tx.commit();
        session.close();
    }
}