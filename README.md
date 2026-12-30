# Employee Management MCP Server

A Java 17 + Spring Boot + Spring AI MCP server exposing employee operations as MCP tools backed by MySQL.

## Requirements
- JDK 17
- Maven 3.6.3+
- MySQL 8+
- An MCP-compatible client (for example, an MCP inspector or desktop AI client)

## 1. Create the database

```sql
CREATE DATABASE employee_mcp_db;
```

The JDBC URL also has `createDatabaseIfNotExist=true`, but the MySQL user must have permission to create databases.

The employee entity maps its Java `id` property to the database column `employee_id`. For a new database, the table can be created with:
```sql
CREATE TABLE employees (
    employee_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE,
    department VARCHAR(255) NOT NULL,
    salary DECIMAL(12,2) NOT NULL
);
```

For an existing table with `employee_id` but without `AUTO_INCREMENT`, run `ALTER TABLE employees MODIFY employee_id INT NOT NULL AUTO_INCREMENT;`. With `spring.jpa.hibernate.ddl-auto=update`, Hibernate adds the missing `email` and `department` columns on startup.

## 2. Configure credentials

Default local values are `root/root`. Change them using environment variables:

Windows PowerShell:
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Linux/macOS:
```bash
export DB_USERNAME=root
export DB_PASSWORD='your_mysql_password'
```

## 3. Run the server

```bash
mvn clean package
mvn spring-boot:run
```

The HTTP MCP endpoint is `/mcp` on port `8080`. The configured transport is Streamable HTTP.

## 4. Swagger UI and REST API

Employee operations are also available as a REST API. Open Swagger UI at:
```text
http://localhost:8080/swagger-ui/index.html
```

The OpenAPI document is available at `http://localhost:8080/v3/api-docs`. REST endpoints are rooted at `/api/employees` and support creating, reading, updating, deleting, and searching employees.

## 5. Tools exposed to an MCP client

- `create_employee`
- `get_employee`
- `get_all_employees`
- `update_employee`
- `delete_employee`
- `find_by_department`
- `find_salary_at_least`

Example prompts to use in a connected MCP client:
- "List all employees."
- "Find employees in the Finance department."
- "Show employees earning at least 50000."
- "Create an employee named Asha in IT with email asha@example.com and salary 65000."

## 6. Connect an MCP client

Configure your MCP-compatible client to connect to:
```text
http://localhost:8080/mcp
```
Choose Streamable HTTP transport. The exact client configuration format depends on the MCP client application.

## Important security notes
This starter is a local learning project, not production-hardened. Neither the REST endpoints nor Spring AI's MCP HTTP transport enforce authentication/authorization. Do not expose port 8080 publicly. Before production, add authentication, authorization, network restrictions, input validation, audit logging, TLS, and explicit approval for destructive operations. Consider restricting or removing employee deletion until authorization and confirmation controls are implemented.

## Project structure

```text
employee-mcp-server/
├── pom.xml
└── src/main/
    ├── java/com/example/employeemcp/
    │   ├── EmployeeMcpServerApplication.java
    │   ├── api/
    │   ├── entity/Employee.java
    │   ├── repository/EmployeeRepository.java
    │   ├── service/EmployeeService.java
    │   └── tools/EmployeeMcpTools.java
    └── resources/application.yml
```

## Version note
The project pins Spring Boot 3.5.16 and Spring AI 1.1.2 as a Java 17-oriented baseline. If Maven reports that a Spring AI artifact version is unavailable or incompatible in your environment, check the current Spring AI BOM compatibility matrix and adjust the BOM version as a matched set rather than changing individual starter versions.
