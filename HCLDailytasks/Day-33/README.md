# Day 33 – JPA Relationships, Pagination & Transactions

## Objective

Implement entity relationships, pagination, sorting, fetch joins, transactions, and optimistic locking.

## Features

- `@OneToMany` and `@ManyToOne` Author–Book relationship.
- Owning side maintained by `Book.author`.
- Cascade operations and orphan removal.
- Lazy loading to avoid unnecessary data retrieval.
- Pagination using `Pageable` and `Page`.
- Sorting using `Sort`.
- Fetch join to reduce N+1 queries.
- Transactional borrowing operation.
- Rollback demonstration.
- Optimistic locking using `@Version`.

## Run

Create the database:

```sql
CREATE DATABASE books_db;
```

Configure MySQL credentials and run:

```bash
mvn spring-boot:run
```

Flyway creates the tables automatically.

## API testing

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/books?page=0&size=5` | Paginated books |
| GET | `/api/v1/books?page=0&size=5&sortBy=price` | Sort books by price |
| GET | `/api/v1/books/search?title=clean&page=0&size=5` | Search with pagination |
| POST | `/api/v1/books/1/borrow?borrower=John` | Borrow a book |

## Transaction rollback test

Successful request:

```http
POST /api/v1/books/1/borrow?borrower=John
```

Failure request:

```http
POST /api/v1/books/1/borrow?borrower=FAIL
```

The second request throws an exception. The transaction rolls back, so no borrow record is saved.

Verify:

```sql
SELECT * FROM borrow_records;
```

## N+1 problem

Without fetch join, loading multiple authors and accessing each author's books can trigger additional queries.

The repository's fetch join loads the author and its books together:

```java
@Query("""
    SELECT DISTINCT a
    FROM Author a
    LEFT JOIN FETCH a.books
    WHERE a.id = :authorId
    """)
Optional<Author> findAuthorWithBooks(Long authorId);
```

## Optimistic locking

The `@Version` field detects concurrent updates.

When two transactions read the same version and both try to update the book, the first successful update increments the version. The second update fails with an optimistic locking exception instead of silently overwriting the first update.

## Important concepts

| Concept | Purpose |
|---|---|
| `@OneToMany` | One author has multiple books |
| `@ManyToOne` | Multiple books belong to one author |
| `FetchType.LAZY` | Loads related data when accessed |
| `JOIN FETCH` | Loads related entities in one query |
| `Pageable` | Controls page number and size |
| `Sort` | Controls ordering |
| `@Transactional` | Executes operations within a transaction |
| `@Version` | Prevents lost updates |

**Note:** The rollback demonstration intentionally throws an exception. This project uses MySQL and Flyway for schema management.