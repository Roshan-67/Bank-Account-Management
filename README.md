# Bank Account Management (Java Swing + MySQL JDBC)

Simple ATM UI with **Check Balance, Deposit, Withdraw** using MySQL for persistence.

## Setup
1. Ensure MySQL is running.
2. Create DB and table:
   ```bash
   mysql -u Roshan -p --execute="source sql/schema.sql"
   ```
3. Update `src/main/resources/application.properties` if needed.

## Build & Run
```bash
mvn clean package
java -jar target/atm-1.0.0-shaded.jar
```

## Notes
- Uses account id `1` by default. Extendable to multi-accounts later.
