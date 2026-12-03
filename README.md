# RoadCare Starter Project

A beginner-friendly Java desktop starter for the RoadCare OOP project.

## Chosen tools
- Java (JDK 17+; JDK 25 LTS is recommended unless your instructor requires another version)
- VS Code + Extension Pack for Java
- Java Swing for the desktop UI
- MySQL Community Server + MySQL Workbench
- JDBC through Maven / MySQL Connector/J
- Git and GitHub

## 1. Open the project
1. Extract this ZIP into a folder such as `Documents/RoadCare`.
2. Open VS Code.
3. Choose **File > Open Folder** and select the extracted `RoadCare-Starter` folder.
4. Install the VS Code **Extension Pack for Java** if it is not already installed.

## 2. Install Java
Install a JDK, not only a JRE. Then open a new VS Code terminal and run:

```powershell
java -version
javac -version
```

Both commands should show an installed JDK version.

## 3. Create the local database
1. Install and start MySQL Community Server.
2. Open MySQL Workbench and connect to your local server.
3. Open `database/roadcare_schema.sql`.
4. Execute the entire script.
5. Create a local MySQL user for the app, for example:

```sql
CREATE USER 'roadcare_app'@'localhost' IDENTIFIED BY 'CHOOSE_A_LOCAL_PASSWORD';
GRANT ALL PRIVILEGES ON roadcare_db.* TO 'roadcare_app'@'localhost';
FLUSH PRIVILEGES;
```

Use your own strong local password. Do not use the example password in production.

## 4. Configure the Java database connection
1. In `src/main/resources`, copy `db.properties.example`.
2. Rename the copy to `db.properties`.
3. Put your local MySQL username and password in `db.properties`.
4. Do not upload `db.properties` to GitHub. It is excluded by `.gitignore`.

## 5. Run RoadCare
Open a VS Code terminal at the project root and run:

```powershell
mvn clean compile exec:java
```

The starter window should open. Click **Test Database Connection**. A success message means Java can connect to your local database.

If VS Code does not recognize `mvn`, install Apache Maven or use the Maven support in your Java setup. The MySQL Connector/J library is managed by Maven through `pom.xml`.

## 6. Current starter scope
This package contains:
- Database schema for users, vehicles, maintenance schedules, maintenance records, and expenses.
- A Swing window to test the database connection.
- An abstract `Vehicle` class and six vehicle subclasses to demonstrate inheritance, constructors, `this`, `super`, encapsulation, validation, and method overriding.

It is a foundation, not the completed RoadCare system. Build the login, CRUD forms, reminders, reporting, and admin features in stages.

## 7. Data and accounting note
`maintenance_records.cost` stores service/repair costs. `expenses.amount` stores other categories such as fuel, insurance, registration, toll, and parking. A total-cost report must add both sources, rather than count maintenance cost twice.

## 8. Suggested GitHub practice
- Commit source code, `pom.xml`, SQL schema, and README.
- Never commit `db.properties`, passwords, database dumps containing real personal data, or private user information.
- Both group members should work on separate branches and merge through pull requests.
