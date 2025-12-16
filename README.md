Below is a **clean, interview-ready README** explaining **how to run the code**.

---

# 📘 README — Running the Spring Boot Account & Payment API

## Prerequisites

Make sure the following are installed:

* **Java JDK 17+**
* **Apache Maven 3.8+**
* **Git** (optional)
* Any REST client (**curl**, **Postman**, or browser)

---

## Project Setup

1. Clone or copy the project

```bash
git clone <your-repo-url>
cd demo
```

2. Build the project

```bash
mvn clean install
```

3. Run the application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

## Available Endpoints

### Create Account

```http
POST /account
Content-Type: application/json
```

Request body:

```json
{
  "firstName": "Paul",
  "lastName": "Olu",
  "age": 30
}
```

---

### Get Account Details

```http
GET /account/{id}
```

Example:

```bash
curl http://localhost:8080/account/1
```

---

### Make Payment

```http
PUT /payment?userId={id}&amount={value}
```

Example (success):

```bash
curl -X PUT "http://localhost:8080/payment?userId=1&amount=10"
```

Example (failure – insufficient funds):

```bash
curl -X PUT "http://localhost:8080/payment?userId=1&amount=50"
```

---

### Create Order

```http
PUT /order?userId={id}&amount={value}
```

---

## Error Handling

All errors return structured JSON responses with:

* HTTP status code
* Business error code
* Human-readable message

Example:

```json
{
  "code": "INSUFFICIENT_FUNDS",
  "message": "Insufficient wallet balance"
}
```

