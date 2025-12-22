CREATE TABLE customers (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL
);

CREATE TABLE products (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          price DOUBLE PRECISION
);

CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        order_date DATE,
                        customer_id BIGINT,
                        CONSTRAINT fk_order_customer
                            FOREIGN KEY (customer_id)
                                REFERENCES customers (id)
);

CREATE TABLE order_product (
                               order_id BIGINT NOT NULL,
                               product_id BIGINT NOT NULL,
                               PRIMARY KEY (order_id, product_id),
                               CONSTRAINT fk_order
                                   FOREIGN KEY (order_id)
                                       REFERENCES orders (id),
                               CONSTRAINT fk_product
                                   FOREIGN KEY (product_id)
                                       REFERENCES products (id)
);
