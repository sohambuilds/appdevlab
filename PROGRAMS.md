# Lab 8 - Java Servlet Programs

A Maven-based Java Servlet web application deployed on Apache Tomcat (port 9091), demonstrating various servlet concepts including form handling, database integration, multi-step workflows, and input validation.

**Tech Stack:** Java 17, Servlet API 4.0.1, MySQL 8.0.33, Tomcat 7 (Maven plugin)
**Database:** MySQL — `company` database with `employee` and `users` tables

---

## Servlets

### 1. DateSrv — `/date`
**File:** `src/main/java/javaservlet/DateSrv.java`

A `GenericServlet` that outputs the current date and time as plain text using `java.util.Date`. Demonstrates the basic `service()` method pattern.

---

### 2. GreetingSrv — `/greeting`
**File:** `src/main/java/javaservlet/GreetingSrv.java`

A `GenericServlet` that returns a time-based greeting with an icon:

| Time Range     | Greeting          |
|----------------|-------------------|
| 05:00 – 11:59  | Good Morning!     |
| 12:00 – 16:59  | Good Afternoon!   |
| 17:00 – 20:59  | Good Evening!     |
| 21:00 – 04:59  | Good Night!       |

Uses `java.util.Calendar` to determine the current hour. Also logs access to the server console.

---

### 3. CalculatorSrv — `/calculator`
**File:** `src/main/java/javaservlet/CalculatorSrv.java`

An `HttpServlet` implementing a simple two-number calculator:

- **GET** — Renders an HTML form with two number inputs and operation buttons (Sum / Product).
- **POST** — Reads the two numbers and the chosen operation, then prints the result.

---

### 4. VoterSrv — `/voter`
**File:** `src/main/java/javaservlet/VoterSrv.java`
**Form:** `src/main/webapp/voter.html`

An `HttpServlet` that checks voter eligibility from a POST form submission. Includes thorough server-side validation:

- Name must not be empty.
- Age must be a valid integer.
- Age must be in the range 0–120.

If age ≥ 18 the user is eligible to vote; otherwise the response states how many years remain.

---

### 5. DBSrv — `/employee`
**File:** `src/main/java/javaservlet/DBSrv.java`
**Form:** `src/main/webapp/employee.html`

An `HttpServlet` that looks up an employee record by employee number from a MySQL database.

- **`init()`** — Opens a JDBC connection (parameters read from `ServletContext`) and prepares the query.
- **`doGet()`** — Executes `SELECT name, job, sal FROM employee WHERE empno=?` and renders results in an HTML table.
- **`destroy()`** — Closes the `PreparedStatement` and connection.

---

### 6. LoginSrv — `/login`
**File:** `src/main/java/javaservlet/LoginSrv.java`
**Form:** `src/main/webapp/login.html`

An `HttpServlet` that authenticates a user against the `users` table in MySQL.

- **`init()`** — Opens a JDBC connection and prepares the login query.
- **`doPost()`** — Executes `SELECT * FROM users WHERE username=? AND password=?`; displays "Login Successful" or an error message.
- **`destroy()`** — Closes database resources.

---

### 7. MaritalSrv — `/marital`
**File:** `src/main/java/javaservlet/MaritalSrv.java`
**Form:** `src/main/webapp/form3.html`

An `HttpServlet` that renders a conditional follow-up form based on marital status submitted via POST.

- **Married** → asks for spouse name and marriage date.
- **Unmarried** → asks for planned marriage date and reason.

Pre-fills the form with the name, age, and address passed from the first form.

---

### 8. RegSOne — `/registerone`
**File:** `src/main/java/javaservlet/RegSOne.java`
**Form:** `src/main/webapp/form.html`

Step 1 of a two-step registration flow. Receives name, password, and profession via POST, then renders the Step 2 form (email and phone). Passes Step 1 data forward using hidden HTML input fields.

---

### 9. RegSTwo — `/registertwo`
**File:** `src/main/java/javaservlet/RegSTwo.java`

Step 2 of the two-step registration flow. Receives email and phone from the Step 2 form and displays a "Registration is successful" confirmation page.

---

### 10. PriceServlet1 — `/priceservlet1`
**File:** `src/main/java/javaservlet/PriceServlet1.java`
**Form:** `src/main/webapp/form2.html`

Step 1 of a two-servlet price-calculation chain. Receives price and item quantity via POST, computes `amount = price × quantity`, then redirects to PriceServlet2 with the amount as a query parameter.

---

### 11. PriceServlet2 — `/priceservlet2`
**File:** `src/main/java/javaservlet/PriceServlet2.java`

Step 2 of the price-calculation chain. Receives the amount via GET and applies a tiered discount:

| Amount       | Discount |
|--------------|----------|
| ≥ 5000       | 30%      |
| ≥ 2000       | 20%      |
| < 2000       | 10%      |

Displays the original amount, discount percentage, and final amount in HTML.

---

## HTML Forms

| File | Purpose | Posts / Gets To |
|------|---------|-----------------|
| `voter.html` | Voter eligibility input (name, age) | `/voter` |
| `login.html` | Login form (username, password) | `/login` |
| `employee.html` | Employee lookup (employee number) | `/employee` |
| `form.html` | Registration Step 1 (name, password, profession) | `/registerone` |
| `form2.html` | Price calculator (price, quantity) | `/priceservlet1` |
| `form3.html` | Marital details (name, age, address, status) | `/marital` |

---

## Configuration

### `web.xml`
Servlet deployment descriptor. Defines all servlet-to-URL mappings and stores shared database connection parameters as `<context-param>` entries:

- **Driver:** `com.mysql.cj.jdbc.Driver`
- **URL:** `jdbc:mysql://localhost:3306/company`
- **User/Password:** configured via context params

### `pom.xml`
Maven build file. Key configuration:
- Java 17 compiler target
- Servlet API 4.0.1 (provided scope)
- MySQL Connector/J 8.0.33
- Tomcat7 Maven plugin — runs on port **9091**

---

## Concepts Demonstrated

| Concept | Where |
|---------|-------|
| `GenericServlet` | DateSrv, GreetingSrv |
| `HttpServlet` (GET/POST) | CalculatorSrv, VoterSrv, LoginSrv, MaritalSrv, DBSrv |
| Server-side input validation | VoterSrv |
| JDBC / PreparedStatement | DBSrv, LoginSrv |
| `init()` / `destroy()` lifecycle | DBSrv, LoginSrv |
| Multi-step form with hidden fields | RegSOne → RegSTwo |
| Servlet-to-servlet redirect | PriceServlet1 → PriceServlet2 |
| Conditional response rendering | MaritalSrv |
| `ServletContext` parameters | DBSrv, LoginSrv |
