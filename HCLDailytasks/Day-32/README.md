# Day 32 – Spring Data JPA, MySQL & Flyway

## Objective

Connect the Books REST API to MySQL using Spring Data JPA and manage database schema changes using Flyway.

## Features

- JPA entity mapping with `@Entity`, `@Id`, and `@GeneratedValue`.
- Repository using `JpaRepository`.
- Derived query: `findByAuthorContainingIgnoreCase()`.
- JPQL query using `@Query`.
- Native SQL query using `@Query(nativeQuery = true)`.
- Flyway database migration.
- Hibernate schema validation.

## Database setup

Create the database in MySQL Workbench:

```sql
CREATE DATABASE books_db;
```

Configure database credentials in `application.properties` or environment variables.

## Run

```bash
mvn spring-boot:run
```

Flyway automatically executes `V1__create_books_table.sql` when the application starts.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/books` | Create book |
| GET | `/api/v1/books` | Get all books |
| GET | `/api/v1/books/1` | Get book by ID |
| GET | `/api/v1/books/search/author?author=James` | Search by author |
| GET | `/api/v1/books/search/price?price=300` | Find books above price |
| GET | `/api/v1/books/search/title?keyword=Clean` | Search by title |
| DELETE | `/api/v1/books/1` | Delete book |

## Sample POST request

```json
{
  "title": "Clean Code",
  "author": "Robert Martin",
  "isbn": "9780132350884",
  "price": 500
}
```

## Verify database

```sql
USE books_db;

SELECT * FROM books;

SELECT * FROM flyway_schema_history;
```

## ddl-auto vs Flyway

| ddl-auto | Flyway |
|---|---|
| Hibernate schema management | Version-controlled migrations |
| Useful during development | Suitable for controlled deployments |
| Can update or recreate schema | Applies ordered migration scripts |
| Not ideal for production schema changes | Recommended for production migrations |

This project uses `ddl-auto=validate` so Hibernate checks the schema without modifying it. Flyway creates and manages the schema.

## Expected outcome

- Books are stored in MySQL.
- Derived and custom queries return matching records.
- Flyway creates the table automatically.
- Hibernate validates entity-to-table mapping.