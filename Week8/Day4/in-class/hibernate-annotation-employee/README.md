# hibernate-annotation-employee

Run from this folder (needs `.env` with `DB_USERNAME` and `DB_PASSWORD`):

```bash
mvn compile exec:java
```

This runs `com.cts.UseNativeQuery`. Logging is set by `.mvn/jvm.config`, which points to `logging.properties`: Hibernate INFO and warning messages are hidden; errors are shown.

`.mvn/jvm.config` also turns off the MySQL driver's abandoned-connection cleanup thread, which otherwise delays exit and prints a warning under Maven.

Note: each run inserts one "Valencia Rodriguez" row into `EMPLOYEE1`.
