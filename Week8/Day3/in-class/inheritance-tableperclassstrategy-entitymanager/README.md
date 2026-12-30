# Single Table Inheritance with EntityManager

Setup the `.env` file with your database credentials:
```
DB_USERNAME=<your_username>
DB_PASSWORD=<your_password>
```

To run without so many logging messages:
``` bash
MAVEN_OPTS="-Djava.util.logging.config.file=$PWD/logging.properties" mvn -q compile exec:java
```