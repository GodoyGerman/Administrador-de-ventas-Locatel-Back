-- crea 3 bases y 3 usuarios con permisos
CREATE DATABASE customers_db;
CREATE DATABASE products_db;
CREATE DATABASE transactions_db;

-- users
CREATE USER customer_user WITH ENCRYPTED PASSWORD 'CustomerPass123';
CREATE USER product_user WITH ENCRYPTED PASSWORD 'ProductPass123';
CREATE USER transaction_user WITH ENCRYPTED PASSWORD 'TransactionPass123';

-- dar permisos
GRANT ALL PRIVILEGES ON DATABASE customers_db TO customer_user;
GRANT ALL PRIVILEGES ON DATABASE products_db TO product_user;
GRANT ALL PRIVILEGES ON DATABASE transactions_db TO transaction_user;
