CREATE TABLE books (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(100) NOT NULL,
                       author VARCHAR(100) NOT NULL,
                       isbn VARCHAR(13) NOT NULL UNIQUE,
                       price DOUBLE NOT NULL
);