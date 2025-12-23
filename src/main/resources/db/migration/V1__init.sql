CREATE TABLE customers (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           email VARCHAR(255)
);

CREATE TABLE products (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          price NUMERIC(10, 2)
);

CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        order_date DATE,
                        customer_id BIGINT,
                        CONSTRAINT fk_orders_customer
                            FOREIGN KEY (customer_id)
                                REFERENCES customers (id)
                                ON DELETE SET NULL
);

CREATE TABLE order_products (
                                order_id BIGINT NOT NULL,
                                product_id BIGINT NOT NULL,
                                PRIMARY KEY (order_id, product_id),
                                CONSTRAINT fk_order_products_order
                                    FOREIGN KEY (order_id)
                                        REFERENCES orders (id)
                                        ON DELETE CASCADE,
                                CONSTRAINT fk_order_products_product
                                    FOREIGN KEY (product_id)
                                        REFERENCES products (id)
                                        ON DELETE CASCADE
);
