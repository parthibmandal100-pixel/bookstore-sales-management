CREATE DATABASE IF NOT EXISTS bookstore_db;
USE bookstore_db;

CREATE TABLE IF NOT EXISTS books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(120) NOT NULL,
    category VARCHAR(80),
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_book_price CHECK (price >= 0),
    CONSTRAINT chk_book_stock CHECK (stock_quantity >= 0)
);

CREATE TABLE IF NOT EXISTS sales (
    sale_id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20) NOT NULL,
    book_title VARCHAR(150) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_sale_qty CHECK (quantity > 0)
);

-- Optional sample data (run once, if desired)
INSERT IGNORE INTO books (isbn, title, author, category, price, stock_quantity)
VALUES
('9780132350884', 'Clean Code', 'Robert C. Martin', 'Programming', 550.00, 8),
('9780262033848', 'Introduction to Algorithms', 'Thomas H. Cormen', 'Computer Science', 850.00, 5),
('9788177587655', 'Wings of Fire', 'A. P. J. Abdul Kalam', 'Biography', 250.00, 12);
