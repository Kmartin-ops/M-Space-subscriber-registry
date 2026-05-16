# Database Connection Setup

The application uses a JDBC-based connection utility (`DBUtil`) to manage database connectivity. 
The database configuration is externalized in a properties file for flexibility and ease of maintenance.

## Configuration method: properties file

Database credentials are stored in:

`src/main/resources/db.properties`

Example configuration:

```properties
db.driver=org.mariadb.jdbc.Driver
db.url=jdbc:mariadb://your_host:your_port/your_database
db.username=your_username
db.password=your_password
```

Adjust `db.url`, `db.username`, and `db.password` to 
match your local MariaDB instance.

## How it works

1. The `DBUtil` class loads the `db.properties` file from the classpath.
2. It reads database credentials using `java.util.Properties`.
3. The JDBC driver is initialized using `Class.forName()`.
4. Connections are created using `DriverManager.getConnection()`.

## Summary

Database connection is fully managed via a properties file and the JDBC utility class, providing a simple, lightweight, framework-free configuration approach.
