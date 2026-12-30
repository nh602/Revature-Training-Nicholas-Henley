package com.cts.persistence;

import io.github.cdimascio.dotenv.Dotenv;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JpaUtility {
    private static EntityManagerFactory factory;

    public static EntityManager getEntityManager() {
        if (factory == null) {
            Dotenv dotenv = Dotenv.load();

            Map<String, String> credentials = new HashMap<>();
            credentials.put("javax.persistence.jdbc.user", dotenv.get("DB_USERNAME"));
            credentials.put("javax.persistence.jdbc.password", dotenv.get("DB_PASSWORD"));

            // "inheritance-pu" is the persistence unit in META-INF/persistence.xml
            factory = Persistence.createEntityManagerFactory("inheritance-pu", credentials);
        }

        return factory.createEntityManager();
    }

    public static void shutdown() {
        if (factory != null) {
            factory.close();
        }
    }
}
