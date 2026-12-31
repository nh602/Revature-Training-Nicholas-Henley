package com.cts.persistence;

import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;


public class HibernateUtility {
    private static StandardServiceRegistry registry;
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if(sessionFactory == null) {
            try {
                Dotenv dotenv = Dotenv.load();

                registry = new StandardServiceRegistryBuilder()
                        .configure() // loads hibernate.cfg.xml
                        .applySetting("hibernate.connection.username", dotenv.get("DB_USERNAME"))
                        .applySetting("hibernate.connection.password", dotenv.get("DB_PASSWORD"))
                        .build();

                /*
                MetadataSources is a class used to provide Hibernate with information about the Java entity classes and their database mappings.
                It helps Hibernate understand:
                    - Which Java classes are mapped to database tables.
                    - Which fields are mapped to table columns.
                    - Which classes are annotated with @Entity.
                    - How Java objects should be mapped to database records.
                */
                MetadataSources metadataSources = new MetadataSources(registry);
                Metadata metadata = metadataSources.getMetadataBuilder().build();
                sessionFactory = metadata.getSessionFactoryBuilder().build();
            } catch(Exception e) {
                // If there's an exception, you need to destroy the registry
                e.printStackTrace();
                shutdown();
            }
        }

        return sessionFactory;
    }

    public static void shutdown() {
        if(sessionFactory != null) {
            sessionFactory.close();
            sessionFactory = null;
        }
        if(registry != null) {
            StandardServiceRegistryBuilder.destroy(registry);
        }
    }
}
