-- =========================
-- Users
-- Passwords are: password123
-- =========================

INSERT INTO users (id, username, password_hash, role, created_at, updated_at)
VALUES
    (1, 'admin', '$2a$10$7EqJtq98hPqEX7fNZaFWoO8N7QqYx3QzZp7rM8W1zJ6y9Qm6rY6qS', 'ADMIN', NOW(), NOW()),
    (2, 'librarian1', '$2a$10$7EqJtq98hPqEX7fNZaFWoO8N7QqYx3QzZp7rM8W1zJ6y9Qm6rY6qS', 'LIBRARIAN', NOW(), NOW()),
    (3, 'staff1', '$2a$10$7EqJtq98hPqEX7fNZaFWoO8N7QqYx3QzZp7rM8W1zJ6y9Qm6rY6qS', 'STAFF', NOW(), NOW());


-- =========================
-- Publishers
-- =========================

INSERT INTO publishers (id, name, created_at, updated_at)
VALUES
    (1, 'Penguin Random House', NOW(), NOW()),
    (2, 'Bloomsbury', NOW(), NOW());


-- =========================
-- Authors
-- =========================

INSERT INTO authors (id, name, created_at, updated_at)
VALUES
    (1, 'George Orwell', NOW(), NOW()),
    (2, 'J.K Rowling', NOW(), NOW());


-- =========================
-- Categories
-- =========================

INSERT INTO categories (id, name, created_at, updated_at)
VALUES
    (1, 'Science Fiction', NOW(), NOW()),
    (2, 'Fantasy', NOW(), NOW());


-- =========================
-- Members
-- =========================

INSERT INTO members
(id, name, email, phone_number, address, created_at, updated_at)
VALUES
    (1, 'Ahmed Ali', 'ahmed@test.com', '01111111111', 'Cairo', NOW(), NOW()),
    (2, 'Mona Hassan', 'mona@test.com', '01222222222', 'Giza', NOW(), NOW());


-- =========================
-- Books
-- =========================

INSERT INTO books
(id, isbn, title, edition, summary, language, publication_year, cover_image_url, publisher_id, created_at, updated_at)
VALUES
    (1, '9780451524935', '1984', 'First Edition',
     'Dystopian novel about surveillance society',
     'English',
     1949,
     NULL,
     1,
     NOW(),
     NOW()),

    (2, '9780747532743', 'Harry Potter',
     'First Edition',
     'Fantasy novel about a young wizard',
     'English',
     1997,
     NULL,
     2,
     NOW(),
     NOW());


-- =========================
-- Book Authors
-- =========================

INSERT INTO book_author(book_id, author_id)
VALUES
    (1,1),
    (2,2);


-- =========================
-- Book Categories
-- =========================

INSERT INTO book_category(book_id, category_id)
VALUES
    (1,1),
    (2,2);


-- =========================
-- Book Copies
-- =========================

INSERT INTO book_copy
(id, barcode, status, book_id, created_at, updated_at)
VALUES
    (1, 'COPY-001', 'AVAILABLE', 1, NOW(), NOW()),
    (2, 'COPY-002', 'AVAILABLE', 1, NOW(), NOW()),
    (3, 'COPY-003', 'AVAILABLE', 2, NOW(), NOW());


-- =========================
-- Borrow Record
-- =========================

INSERT INTO borrow_record
(id, member_id, book_copy_id, borrow_date, due_date, return_date, status, created_at, updated_at)
VALUES
    (1,
     1,
     2,
     NOW(),
     NOW() + INTERVAL '7 days',
     NULL,
     'BORROWED',
     NOW(),
     NOW());


-- =========================
-- Audit Logs
-- =========================

INSERT INTO audit_logs
(id, user_id, action, entity_name, entity_id, details, created_at, updated_at)
VALUES
    (1,
     2,
     'CREATE',
     'Book',
     1,
     'Created book 1984',
     NOW(),
     NOW());