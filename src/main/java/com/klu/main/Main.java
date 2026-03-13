package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Product;

public class Main {
    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Product.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // 2. Add 5-8 product records
        session.save(new Product(101, "Laptop", "Electronics", 65000, 10));
        session.save(new Product(102, "Mouse", "Electronics", 500, 50));
        session.save(new Product(103, "Keyboard", "Electronics", 1500, 30));
        session.save(new Product(104, "Notebook", "Stationary", 100, 100));
        session.save(new Product(105, "Pen", "Stationary", 20, 200));
        session.save(new Product(106, "Monitor", "Electronics", 12000, 15));
        session.save(new Product(107, "Chair", "Furniture", 4500, 8));
        session.save(new Product(108, "Table", "Furniture", 8000, 5));

        tx.commit();

        // 3a. Sort by price ascending
        System.out.println("\nProducts sorted by price ascending:");
        Query<Product> q1 = session.createQuery("from Product order by price asc", Product.class);
        List<Product> list1 = q1.list();
        for (Product p : list1) {
            System.out.println(p);
        }

        // 3b. Sort by price descending
        System.out.println("\nProducts sorted by price descending:");
        Query<Product> q2 = session.createQuery("from Product order by price desc", Product.class);
        List<Product> list2 = q2.list();
        for (Product p : list2) {
            System.out.println(p);
        }

        // 4. Sort by quantity highest first
        System.out.println("\nProducts sorted by quantity descending:");
        Query<Product> q3 = session.createQuery("from Product order by quantity desc", Product.class);
        List<Product> list3 = q3.list();
        for (Product p : list3) {
            System.out.println(p);
        }

        // 5a. First 3 products
        System.out.println("\nFirst 3 products:");
        Query<Product> q4 = session.createQuery("from Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        List<Product> list4 = q4.list();
        for (Product p : list4) {
            System.out.println(p);
        }

        // 5b. Next 3 products
        System.out.println("\nNext 3 products:");
        Query<Product> q5 = session.createQuery("from Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        List<Product> list5 = q5.list();
        for (Product p : list5) {
            System.out.println(p);
        }

        // 6a. Count total number of products
        Query<Long> q6 = session.createQuery("select count(*) from Product", Long.class);
        Long totalCount = q6.uniqueResult();
        System.out.println("\nTotal number of products: " + totalCount);

        // 6b. Count products where quantity > 0
        Query<Long> q7 = session.createQuery("select count(*) from Product where quantity > 0", Long.class);
        Long availableCount = q7.uniqueResult();
        System.out.println("Products where quantity > 0: " + availableCount);

        // 6c. Count products grouped by description
        System.out.println("\nCount products grouped by description:");
        Query<Object[]> q8 = session.createQuery(
                "select description, count(*) from Product group by description",
                Object[].class);
        List<Object[]> list6 = q8.list();
        for (Object[] row : list6) {
            System.out.println("Description: " + row[0] + " Count: " + row[1]);
        }

        // 6d. Minimum and maximum price
        Query<Object[]> q9 = session.createQuery("select min(price), max(price) from Product", Object[].class);
        Object[] result = q9.uniqueResult();
        System.out.println("\nMinimum price: " + result[0]);
        System.out.println("Maximum price: " + result[1]);

        // 7. GROUP BY description
        System.out.println("\nGroup by description:");
        Query<Object[]> q10 = session.createQuery(
                "select description, count(*) from Product group by description",
                Object[].class);
        List<Object[]> list7 = q10.list();
        for (Object[] row : list7) {
            System.out.println("Description: " + row[0] + " Count: " + row[1]);
        }

        // 8. WHERE price range
        System.out.println("\nProducts with price between 1000 and 10000:");
        Query<Product> q11 = session.createQuery(
                "from Product where price between 1000 and 10000",
                Product.class);
        List<Product> list8 = q11.list();
        for (Product p : list8) {
            System.out.println(p);
        }

        // 9a. Names starting with certain letters
        System.out.println("\nNames starting with 'M':");
        Query<Product> q12 = session.createQuery(
                "from Product where pname like 'M%'",
                Product.class);
        List<Product> list9 = q12.list();
        for (Product p : list9) {
            System.out.println(p);
        }

        // 9b. Names ending with certain letters
        System.out.println("\nNames ending with 'r':");
        Query<Product> q13 = session.createQuery(
                "from Product where pname like '%r'",
                Product.class);
        List<Product> list10 = q13.list();
        for (Product p : list10) {
            System.out.println(p);
        }

        // 9c. Names containing substring anywhere
        System.out.println("\nNames containing 'top':");
        Query<Product> q14 = session.createQuery(
                "from Product where pname like '%top%'",
                Product.class);
        List<Product> list11 = q14.list();
        for (Product p : list11) {
            System.out.println(p);
        }

        // 9d. Names with exact character length
        System.out.println("\nNames with exact length 5:");
        Query<Product> q15 = session.createQuery(
                "from Product where length(pname)=5",
                Product.class);
        List<Product> list12 = q15.list();
        for (Product p : list12) {
            System.out.println(p);
        }

        session.close();
        factory.close();
    }
}