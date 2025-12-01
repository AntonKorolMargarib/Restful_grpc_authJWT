-- Таблица адресов
CREATE TABLE address (
                         id SERIAL PRIMARY KEY,
                         country VARCHAR(100) NOT NULL,
                         city VARCHAR(100) NOT NULL,
                         street VARCHAR(200) NOT NULL,
                         house_number VARCHAR(10) NOT NULL,
                         apartment_number VARCHAR(10),
                         postal_code VARCHAR(6) NOT NULL,
                         created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица клиентов
CREATE TABLE client (
                        id SERIAL PRIMARY KEY,
                        client_name VARCHAR(50) NOT NULL,
                        client_surname VARCHAR(50) NOT NULL,
                        birthday DATE NOT NULL,
                        gender VARCHAR(10) NOT NULL,
                        registration_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        address_id INTEGER NOT NULL,
                        FOREIGN KEY (address_id) REFERENCES address(id)
);

-- Таблица поставщиков
CREATE TABLE supplier (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          address_id INTEGER NOT NULL,
                          phone_number VARCHAR(20) NOT NULL,
                          email VARCHAR(100),
                          created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          FOREIGN KEY (address_id) REFERENCES address(id)
);

-- Таблица изображений товаров
CREATE TABLE product_image (
                               id UUID PRIMARY KEY,
                               image BYTEA NOT NULL,
                               upload_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица товаров
CREATE TABLE product (
                         id SERIAL PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         category VARCHAR(50) NOT NULL,
                         price DECIMAL(10, 2) NOT NULL,
                         available_stock INTEGER NOT NULL,
                         description TEXT,
                         last_update_date TIMESTAMP,
                         supplier_id INTEGER NOT NULL,
                         image_id UUID,
                         FOREIGN KEY (supplier_id) REFERENCES supplier(id),
                         FOREIGN KEY (image_id) REFERENCES product_image(id)
);