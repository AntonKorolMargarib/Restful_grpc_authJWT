
-- Заполнение таблицы address (адреса)
INSERT INTO address (country, city, street, house_number, apartment_number, postal_code)
VALUES
    ('Russia', 'Moscow', 'Lenina', '10', '15', '101000'),
    ('Russia', 'Moscow', 'Tverskaya', '25', null, '101100'),
    ('Russia', 'Saint Petersburg', 'Nevsky Prospect', '5', '10', '190000'),
    ('Russia', 'Kazan', 'Baumana', '12', null, '420000'),
    ('Russia', 'Novosibirsk', 'Gogolya', '3', '7', '630000'),
    ('Russia', 'Ekaterinburg', 'Malysheva', '8', null, '620000'),
    ('Russia', 'Sochi', 'Navaginskaya', '1', '3', '354000'),
    ('Russia', 'Vladivostok', 'Svetlanskaya', '10', null, '690000'),
    ('Russia', 'Kaliningrad', 'Leninsky Prospect', '20', '5', '236000'),
    ('Russia', 'Krasnodar', 'Krasnaya', '30', null, '350000');

-- Заполнение таблицы supplier (поставщики)
INSERT INTO supplier (name, address_id, phone_number, email)
VALUES
    ('TechElectro', 1, '+7 495 111-11-11', 'info@techelectro.ru'),
    ('HomeTech', 2, '+7 495 222-22-22', 'sales@hometech.ru'),
    ('SmartDevices', 3, '+7 812 333-33-33', 'contact@smartdevices.spb.ru'),
    ('KitchenPro', 4, '+7 843 444-44-44', 'support@kitchenpro.ru'),
    ('ColdTech', 5, '+7 383 555-55-55', 'cold@coldtech.ru'),
    ('PowerSuppliers', 6, '+7 343 666-66-66', 'order@powersuppliers.ru'),
    ('BlackSea Electronics', 7, '+7 862 777-77-77', 'info@bselectro.ru'),
    ('FarEast Tech', 8, '+7 423 888-88-88', 'sales@farteast.ru'),
    ('Baltic Gadgets', 9, '+7 401 999-99-99', 'contact@balticgadgets.ru'),
    ('Southern Electronics', 10, '+7 861 000-00-00', 'info@southelectronics.ru');

-- Заполнение таблицы product_image (изображения товаров)
-- В реальном проекте здесь должны быть BLOB-данные изображений
INSERT INTO product_image (id, image, upload_date)
VALUES
    (gen_random_uuid(), 'image1.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image2.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image3.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image4.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image5.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image6.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image7.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image8.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image9.jpg', CURRENT_TIMESTAMP),
    (gen_random_uuid(), 'image10.jpg', CURRENT_TIMESTAMP);

-- Заполнение таблицы product (товары)
INSERT INTO product (name, category, price, available_stock, description, supplier_id, image_id)
VALUES
    ('Холодильник BOSCH KGN39', 'Холодильники', 89999, 5, 'No Frost, 393 л', 1, (SELECT id FROM product_image LIMIT 1 OFFSET 0)),
  ('Телевизор Samsung QE55Q70', 'Телевизоры', 129999, 3, 'QLED 4K, 55"', 2, (SELECT id FROM product_image LIMIT 1 OFFSET 1)),
  ('Пылесос Dyson V11', 'Пылесосы', 69999, 7, 'Беспроводной, 60 мин работы', 3, (SELECT id FROM product_image LIMIT 1 OFFSET 2)),
  ('Кофемашина DeLonghi ECAM', 'Кофемашины', 45999, 2, 'Автоматическая, капучинатор', 4, (SELECT id FROM product_image LIMIT 1 OFFSET 3)),
  ('Микроволновка LG MS23', 'Микроволновки', 15999, 10, '23 л, гриль', 5, (SELECT id FROM product_image LIMIT 1 OFFSET 4)),
  ('Посудомойка Electrolux ESL', 'Посудомоечные машины', 54999, 4, 'Встраиваемая, 14 комплектов', 6, (SELECT id FROM product_image LIMIT 1 OFFSET 5)),
  ('Блендер Philips HR3655', 'Блендеры', 8999, 12, 'Мощность 1000 Вт', 7, (SELECT id FROM product_image LIMIT 1 OFFSET 6)),
  ('Утюг Braun TS 785', 'Утюги', 5999, 15, 'Парогенератор 240 г/мин', 8, (SELECT id FROM product_image LIMIT 1 OFFSET 7)),
  ('Фен Rowenta CV 5510', 'Фены', 3999, 8, 'Мощность 2300 Вт', 9, (SELECT id FROM product_image LIMIT 1 OFFSET 8)),
  ('Мультиварка Redmond RMC', 'Мультиварки', 12999, 6, '5 л, 15 программ', 10, (SELECT id FROM product_image LIMIT 1 OFFSET 9));

-- Заполнение таблицы client (клиенты)
INSERT INTO client (client_name, client_surname, birthday, gender, address_id)
VALUES
    ('Иван', 'Иванов', '1990-05-15', 'male', 1),
    ('Мария', 'Петрова', '1985-08-22', 'female', 2),
    ('Алексей', 'Сидоров', '1995-02-10', 'male', 3),
    ('Елена', 'Кузнецова', '1988-11-30', 'female', 4),
    ('Дмитрий', 'Смирнов', '1992-07-18', 'male', 5),
    ('Ольга', 'Васильева', '1983-04-25', 'female', 6),
    ('Андрей', 'Попов', '1998-09-05', 'male', 7),
    ('Наталья', 'Морозова', '1980-12-12', 'female', 8),
    ('Сергей', 'Новиков', '1993-03-08', 'male', 9),
    ('Анна', 'Федорова', '1987-06-20', 'female', 10);