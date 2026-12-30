package com.cts;

import com.cts.dao.ProductDao;
import com.cts.entity.Product;
import com.cts.persistence.HibernateUtility;

public class Main {
    public static void main(String[] args) {
        ProductDao dao = new ProductDao();

        try {
            // The database generates the ids, so the 0 passed here is ignored
            Product laptop = new Product(0, "Laptop", 999.99);
            Product mouse = new Product(0, "Mouse", 24.99);
            Product keyboard = new Product(0, "Keyboard", 74.50);

            System.out.println("--- save ---");
            dao.save(laptop);
            dao.save(mouse);
            dao.save(keyboard);
            printAll(dao);

            System.out.println("--- findById ---");
            Product found = dao.findById(laptop.getId());
            print(found);

            System.out.println("--- update ---");
            found.setPrice(899.99);
            dao.update(found);
            print(dao.findById(found.getId()));

            System.out.println("--- delete ---");
            dao.delete(mouse);
            System.out.println("Mouse after delete: " + dao.findById(mouse.getId()));
            printAll(dao);
        } finally {
            HibernateUtility.shutdown();
        }
    }

    private static void printAll(ProductDao dao) {
        System.out.println("All products:");
        dao.findAll().forEach(Main::print);
    }

    private static void print(Product p) {
        System.out.printf("  %d: %s $%.2f%n", p.getId(), p.getProductName(), p.getPrice());
    }
}
