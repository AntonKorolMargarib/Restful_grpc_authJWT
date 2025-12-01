INSERT INTO users (email, password, first_name, last_name, phone_number, created_at, updated_at)
VALUES
(
    'admin@shop.com',
    -- Хэш для пароля 'password123'
    '$2a$10$8.4.i/m6aCwym7A6YPr/iOubBDjX3cCf8gru2d2O.fLqxsj3Q57wO',
    'Admin',
    'User',
    '123456789',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),
(
    'customer@shop.com',
    -- Хэш для пароля 'password123'
    '$2a$10$8.4.i/m6aCwym7A6YPr/iOubBDjX3cCf8gru2d2O.fLqxsj3Q57wO',
    'Regular',
    'Customer',
    '987654321',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);