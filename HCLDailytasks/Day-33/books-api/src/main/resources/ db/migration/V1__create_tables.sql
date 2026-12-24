CREATE TABLE authors (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(150) NOT NULL
);

CREATE TABLE books (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(150) NOT NULL,
                       isbn VARCHAR(20) NOT NULL UNIQUE,
                       price DOUBLE NOT NULL,
                       author_id BIGINT NOT NULL,
                       version BIGINT DEFAULT 0,
                       CONSTRAINT fk_book_author
                           FOREIGN KEY (author_id) REFERENCES authors(id)
);

CREATE TABLE borrow_records (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                book_id BIGINT NOT NULL,
                                borrower_name VARCHAR(150) NOT NULL,
                                borrowed_at DATETIME,
                                CONSTRAINT fk_borrow_book
                                    FOREIGN KEY (book_id) REFERENCES books(id)
);