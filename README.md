# ☕ Coffee Rating App

A simple Coffee Rating Application developed using Java Spring Boot and SQLite.

## Features

- Display a list of coffees.
- Vote for your favourite coffee.
- Automatically update vote counts.
- Display coffees based on vote rankings.
- Highlight the most popular coffee.
- Show total votes.
- Store votes permanently using SQLite.
- Handle invalid coffee IDs.

## Technologies Used

- Java
- Spring Boot
- SQLite Database
- JDBC
- HTML
- CSS
- JavaScript
- Maven

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/items` | Get all coffees |
| POST | `/items/{id}/vote` | Vote for a coffee |

## Coffee Items

1. Cappuccino
2. Espresso
3. Latte
4. Mocha
5. Cold Coffee

## How to Run

1. Clone or download this repository.
2. Open the project in VS Code.
3. Open the terminal.
4. Run the following command:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Open your browser:

`http://localhost:8081/`

## Developer

**Anitha Nagathota**

GitHub: [233ta05150-Anitha](https://github.com/233ta05150-Anitha)