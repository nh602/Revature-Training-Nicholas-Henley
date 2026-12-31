# assignment2-queries

Queries for `docs/Assignment2-Queries.md`, against the `Employee_JPA1` table in `hibernate_practice`.

Copy `.env.example` to `.env`, fill in `DB_USERNAME` and `DB_PASSWORD`, then run from this folder:

```bash
mvn compile exec:java                                        # all four assignments
mvn compile exec:java -Dexec.mainClass=com.cts.UseHQL        # just one
```

The other classes are `UseNativeQuery`, `UseJPQL` and `UseCriteriaApi`.

Hibernate creates the table on first run. Sample rows are added only when the table is empty.
