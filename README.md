# Order management system

A Java Swing app that manages clients, products and orders in a PostgreSQL database. University project for the Fundamental Programming Techniques course, 2022.

You can add, edit, delete and list clients and products. An order checks the stock, reduces it, and writes a bill to a text file.

## How it works

- `DataAccess`: `AbstractDAO<T>` uses reflection to build the SQL queries and to turn rows into objects. The client, product and order classes extend it.
- `BusinessLogic`: validators for age, price and stock.
- `Presentation`: the Swing windows.
- `Controller`: connects the windows to the other layers.

## Run it

1. Start PostgreSQL on `localhost:5432`. The login is set in `ConnectionFactory.java`.
2. Create the tables. This SQL is reconstructed from the model classes:

```sql
CREATE SCHEMA pt_3;
CREATE TABLE pt_3."Client"  (id INT PRIMARY KEY, cl_name TEXT, age INT, address TEXT);
CREATE TABLE pt_3."Product" (id INT PRIMARY KEY, pr_name TEXT, stock INT, price INT);
CREATE TABLE pt_3."Order"   (id INT PRIMARY KEY, product_id INT, client_id INT, amount INT);
```

3. Open the folder in IntelliJ IDEA with JDK 17 and run `Controller.Main`. The windows are IntelliJ `.form` files, so the app does not run from the Maven command line.

The full write-up is in [docs/documentation.pdf](docs/documentation.pdf).
