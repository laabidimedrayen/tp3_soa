# REST Calculator Service

A RESTful Calculator Web Service built with Jakarta EE (JAX-RS) and Jersey implementation, following SOA architecture principles.

## 📋 Features

- ✅ **Addition** - Add two numbers
- ✅ **Soustraction** - Subtract two numbers  
- ✅ **Multiplication** - Multiply two numbers
- ✅ **Division** - Divide two numbers (with error handling)
- ✅ JSON response format
- ✅ Proper error handling for edge cases

## 🛠️ Technology Stack

| Component | Technology |
|-----------|------------|
| Java | 11+ |
| Build Tool | Apache Maven |
| JAX-RS | Jersey 3.1.3 |
| Server | Apache Tomcat 10.x |
| Packaging | WAR |

## 📁 Project Structure

```
calculator-rest/
├── src/main/java/com/soa/calculator/
│   ├── model/
│   │   └── Operation.java      # Data model
│   ├── service/
│   │   └── Calculatrice.java   # Business logic
│   ├── resource/
│   │   └── CalculRest.java     # REST endpoints
│   └── config/
│       └── RestApplication.java # JAX-RS config
├── src/main/webapp/WEB-INF/
│   └── web.xml                  # Deployment descriptor
├── pom.xml
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Apache Maven 3.6+
- Apache Tomcat 10.x

### Build

```bash
cd calculator-rest
mvn clean package
```

This will generate `target/calculator-rest.war`

### Deploy

1. Copy `target/calculator-rest.war` to `<TOMCAT_HOME>/webapps/`
2. Start Tomcat: `<TOMCAT_HOME>/bin/startup.bat` (Windows) or `startup.sh` (Linux)
3. Access API at: `http://localhost:8080/calculator-rest/api/calculatrice/`

## 📡 API Endpoints

Base URL: `http://localhost:8080/calculator-rest/api/calculatrice`

### Addition
```
GET /addition?a={number}&b={number}
```
**Example:** `/addition?a=10&b=5`
**Response:**
```json
{
  "operande1": 10.0,
  "operande2": 5.0,
  "operateur": "+",
  "resultat": 15.0
}
```

### Soustraction
```
GET /soustraction?a={number}&b={number}
```
**Example:** `/soustraction?a=10&b=3`
**Response:**
```json
{
  "operande1": 10.0,
  "operande2": 3.0,
  "operateur": "-",
  "resultat": 7.0
}
```

### Multiplication
```
GET /multiplication?a={number}&b={number}
```
**Example:** `/multiplication?a=4&b=7`
**Response:**
```json
{
  "operande1": 4.0,
  "operande2": 7.0,
  "operateur": "*",
  "resultat": 28.0
}
```

### Division
```
GET /division?a={number}&b={number}
```
**Example:** `/division?a=20&b=4`
**Response:**
```json
{
  "operande1": 20.0,
  "operande2": 4.0,
  "operateur": "/",
  "resultat": 5.0
}
```

**Division by Zero Example:** `/division?a=10&b=0`
**Response (HTTP 400):**
```json
{
  "erreur": "Division par zéro impossible"
}
```

## 🧪 Testing with cURL

```bash
# Addition
curl "http://localhost:8080/calculator-rest/api/calculatrice/addition?a=10&b=5"

# Soustraction
curl "http://localhost:8080/calculator-rest/api/calculatrice/soustraction?a=10&b=3"

# Multiplication
curl "http://localhost:8080/calculator-rest/api/calculatrice/multiplication?a=4&b=7"

# Division
curl "http://localhost:8080/calculator-rest/api/calculatrice/division?a=20&b=4"

# Division by zero (error case)
curl "http://localhost:8080/calculator-rest/api/calculatrice/division?a=10&b=0"
```

## 📐 Architecture

```
Client (Postman/Browser)
        │
        ▼
   HTTP Request
        │
        ▼
   Tomcat Server
        │
        ▼
Jersey Servlet Container
        │
        ▼
   RestApplication
        │
        ▼
  CalculRest Resource ──► Calculatrice Service
        │
        ▼
   Operation Model
        │
        ▼
   JSON Response
```

## 👨‍💻 Author

SOA Team - TP3

## 📄 License

This project is for educational purposes.
