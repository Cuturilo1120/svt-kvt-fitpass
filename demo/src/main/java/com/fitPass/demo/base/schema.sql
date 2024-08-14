DROP SCHEMA IF EXISTS fitpass_db;
CREATE SCHEMA fitpass_db DEFAULT CHARACTER SET utf8;
USE fitpass_db;

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('john.doe@example.com', 'password123', 'John', 'Doe', '2023-01-01', '123-456-7890', '1990-05-15', '123 Main St', 'Springfield', '12345', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('jane.smith@example.com', 'securePass!456', 'Jane', 'Smith', '2023-02-10', '987-654-3210', '1985-10-20', '456 Elm St', 'Shelbyville', '67890', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('alice.johnson@example.com', 'myPass789', 'Alice', 'Johnson', '2023-03-05', '555-555-5555', '1978-07-22', '789 Oak St', 'Capital City', '54321', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('bob.brown@example.com', 'BobSecure!2023', 'Bob', 'Brown', '2023-04-12', '444-444-4444', '1992-11-30', '321 Pine St', 'Ogdenville', '09876', NULL, 'User');
