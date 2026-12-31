package com.cts;

import com.cts.persistence.HibernateUtility;

/** Runs all four assignments in order. */
public class Main {
    public static void main(String[] args) {
        try {
            DataSeeder.seed();
            UseHQL.run();
            UseNativeQuery.run();
            UseJPQL.run();
            UseCriteriaApi.run();
        } finally {
            HibernateUtility.shutdown();
        }
    }
}
