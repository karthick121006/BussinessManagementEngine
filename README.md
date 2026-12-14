# Business Management Engine (Core Java)

A modular Java 17 console application demonstrating object-oriented programming, Java Collections, Streams, Lambdas, custom exceptions, and JUnit 5 testing.

## Features
- **Encapsulation:** private employee fields with controlled access.
- **Inheritance:** `Manager` and `Developer` extend the abstract `Employee` class.
- **Abstraction:** `Employee` defines the common employee contract.
- **Record:** immutable `EmployeeRecord` data model.
- **Collections:** `List` stores employees, `Set` prevents duplicate IDs, and `Map` provides fast ID lookup.
- **Streams and Lambdas:** salary sorting, filtering, mapping, and aggregate calculations.
- **Custom exceptions:** checked `EmployeeNotFoundException` and unchecked `InvalidSalaryException`.
- **JUnit 5:** automated tests for core business rules.

## Requirements
- JDK 17 or later
- Apache Maven 3.8+

## Run the application
From the project root:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.business.Main"
```

If the Maven Exec plugin is not available locally, compile and run with an IDE or add the exec plugin to `pom.xml`.

## Run tests

```bash
mvn test
```

## Project structure

```text
src/
  main/java/com/business/
    Main.java
    model/
      Employee.java
      Manager.java
      Developer.java
      EmployeeRecord.java
    service/
      EmployeeService.java
    exception/
      EmployeeNotFoundException.java
      InvalidSalaryException.java
  test/java/com/business/service/
    EmployeeServiceTest.java
pom.xml
README.md
```

## Example business rules
1. Employee IDs must be positive and unique.
2. Employee names and developer programming languages cannot be blank.
3. Salaries must be finite and non-negative.
4. Looking up or removing a missing employee raises a checked exception.
5. Employees can be sorted by salary and filtered by minimum salary.

## GitHub upload
Create a new empty GitHub repository, then run these commands from this folder:

```bash
git init
git add .
git commit -m "Build Core Java Business Management Engine"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/business-management-engine.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username.
