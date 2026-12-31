package com.cts.persistence;

import java.util.Map;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import io.github.cdimascio.dotenv.Dotenv;

public class JpaUtility {
    /** Builds the "employee-pu" unit from persistence.xml, with credentials from .env. */
    public static EntityManagerFactory createEntityManagerFactory() {
        Dotenv dotenv = Dotenv.load();

        return Persistence.createEntityManagerFactory("employee-pu", Map.of(
                "javax.persistence.jdbc.user", dotenv.get("DB_USERNAME"),
                "javax.persistence.jdbc.password", dotenv.get("DB_PASSWORD")));
    }
}
