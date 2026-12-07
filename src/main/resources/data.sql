-- Du lieu mau
INSERT INTO categories (category_name, icon) VALUES ('Điện thoại', NULL);
INSERT INTO categories (category_name, icon) VALUES ('Laptop', NULL);
INSERT INTO categories (category_name, icon) VALUES ('Phụ kiện', NULL);

INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('iPhone 15', 10, 21990000, NULL, 'Điện thoại Apple', 5, CURRENT_TIMESTAMP, 1, 1);
INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('Samsung Galaxy S24', 8, 18990000, NULL, 'Điện thoại Samsung', 10, CURRENT_TIMESTAMP, 1, 1);
INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('MacBook Air M3', 5, 27990000, NULL, 'Laptop Apple', 0, CURRENT_TIMESTAMP, 1, 2);
INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('Dell XPS 13', 4, 32990000, NULL, 'Laptop Dell', 3, CURRENT_TIMESTAMP, 1, 2);
INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('Tai nghe AirPods Pro', 20, 5490000, NULL, 'Phụ kiện Apple', 0, CURRENT_TIMESTAMP, 1, 3);
INSERT INTO products (product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES ('Sạc nhanh 65W', 50, 690000, NULL, 'Phụ kiện sạc', 0, CURRENT_TIMESTAMP, 1, 3);
