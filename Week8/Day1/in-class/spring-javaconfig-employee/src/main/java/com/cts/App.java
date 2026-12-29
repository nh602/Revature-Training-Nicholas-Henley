package com.cts;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.beans.Product;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        Product product = context.getBean("product1", Product.class);
        product.display();

        context.close();
    }
}
