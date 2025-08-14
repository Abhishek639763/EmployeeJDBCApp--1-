-- PostgreSQL
CREATE DATABASE employees_db;
-- After creating the database, connect to it and run:
CREATE TABLE IF NOT EXISTS employees (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  role VARCHAR(50) NOT NULL,
  salary NUMERIC(10,2) NOT NULL
);