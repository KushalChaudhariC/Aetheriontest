-- Baseline schema

CREATE TABLE customers (id uuid PRIMARY KEY, email text NOT NULL, name text NOT NULL,
  country text NOT NULL, created_at timestamp NOT NULL);
CREATE TABLE categories (id serial PRIMARY KEY, name text NOT NULL, parent_id int);
CREATE TABLE products (id uuid PRIMARY KEY, sku text NOT NULL, name text NOT NULL, description text NOT NULL,
  price numeric(10,2) NOT NULL, category_id int NOT NULL REFERENCES categories, created_at timestamp NOT NULL);
CREATE TABLE orders (id uuid PRIMARY KEY, customer_id uuid NOT NULL REFERENCES customers,
  status text NOT NULL, total numeric(12,2) NOT NULL, placed_at timestamp NOT NULL, shipped_at timestamp);
CREATE TABLE order_items (id bigserial PRIMARY KEY, order_id uuid NOT NULL REFERENCES orders,
  product_id uuid NOT NULL REFERENCES products, quantity int NOT NULL, unit_price numeric(10,2) NOT NULL);
CREATE TABLE reviews (id bigserial PRIMARY KEY, product_id uuid NOT NULL REFERENCES products,
  customer_id uuid NOT NULL REFERENCES customers, rating int NOT NULL, body text NOT NULL, created_at timestamp NOT NULL);
CREATE TABLE audit_log (id bigserial PRIMARY KEY, entity_type text NOT NULL, entity_id bigint NOT NULL,
  action text NOT NULL, payload jsonb NOT NULL, created_at timestamp NOT NULL);
CREATE INDEX idx_customers_email ON customers(email);
CREATE INDEX idx_orders_placed_at ON orders(placed_at);
CREATE INDEX idx_reviews_product ON reviews(product_id);
