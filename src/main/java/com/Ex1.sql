DROP DATABASE IF EXISTS pharmacy_db;

CREATE DATABASE pharmacy_db;

USE pharmacy_db;



GRANT ALL PRIVILEGES ON pharmacy_db.* TO 'root'@'localhost';
FLUSH PRIVILEGES;