DROP SCHEMA IF EXISTS fitpass_db;
CREATE SCHEMA fitpass_db DEFAULT CHARACTER SET utf8;
USE fitpass_db;

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('john.doe@example.com', '123', 'John', 'Doe', '2023-01-01', '123-456-7890', '1990-05-15', '123 Main St', 'Springfield', '12345', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('jane.smith@example.com', '123', 'Jane', 'Smith', '2023-02-10', '987-654-3210', '1985-10-20', '456 Elm St', 'Shelbyville', '67890', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('alice.johnson@example.com', '123', 'Alice', 'Johnson', '2023-03-05', '555-555-5555', '1978-07-22', '789 Oak St', 'Capital City', '54321', NULL, 'User');

INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES ('bob.brown@example.com', '123', 'Bob', 'Brown', '2023-04-12', '444-444-4444', '1992-11-30', '321 Pine St', 'Ogdenville', '09876', NULL, 'User');


INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('City Gym', 'A premium fitness facility in the heart of the city', '2023-01-10', '123 Main St', 'Springfield', 4.5, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('Fitness World', 'Well-equipped gym offering fitness programs and classes', '2023-02-15', '456 Elm St', 'Shelbyville', 4.2, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('The Wellness Center', 'State-of-the-art wellness and rehabilitation center', '2023-03-20', '789 Oak St', 'Capital City', 4.8, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('PowerHouse Gym', 'A modern gym with high-end fitness equipment and personal training', '2023-04-05', '321 Pine St', 'Ogdenville', 4.7, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('Elite Fitness Studio', 'Exclusive fitness studio offering personalized training programs', '2023-05-10', '222 Cedar Rd', 'North Haverbrook', 4.9, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('Zen Yoga Center', 'A peaceful environment offering various yoga and meditation classes', '2023-06-15', '678 Maple Ave', 'Springfield', 4.6, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('Core Fitness Hub', 'A gym focused on functional training and bodyweight exercises', '2023-07-01', '111 Birch Blvd', 'Shelbyville', 4.3, true);

INSERT INTO facilities (name, description, created_at, address, city, total_rating, active)
VALUES ('24/7 Fitness', 'A fully equipped gym open 24 hours for members', '2023-08-20', '999 King St', 'Capital City', 4.1, true);


INSERT INTO work_days (day, from_time, until_time, valid_from, facility_id) VALUES
 ('MONDAY', '08:00:00', '20:00:00', '2023-01-10', 1),
 ('TUESDAY', '08:00:00', '20:00:00', '2023-01-10', 1),
 ('WEDNESDAY', '08:00:00', '20:00:00', '2023-01-10', 1),
 ('THURSDAY', '08:00:00', '20:00:00', '2023-01-10', 1),
 ('FRIDAY', '08:00:00', '22:00:00', '2023-01-10', 1),
 ('SATURDAY', '09:00:00', '18:00:00', '2023-01-10', 1),
 ('SUNDAY', '10:00:00', '16:00:00', '2023-01-10', 1),

 ('MONDAY', '06:00:00', '21:00:00', '2023-02-15', 2),
 ('TUESDAY', '06:00:00', '21:00:00', '2023-02-15', 2),
 ('WEDNESDAY', '06:00:00', '21:00:00', '2023-02-15', 2),
 ('THURSDAY', '06:00:00', '21:00:00', '2023-02-15', 2),
 ('FRIDAY', '06:00:00', '22:00:00', '2023-02-15', 2),
 ('SATURDAY', '08:00:00', '18:00:00', '2023-02-15', 2),
 ('SUNDAY', '09:00:00', '16:00:00', '2023-02-15', 2),

 ('MONDAY', '07:00:00', '20:00:00', '2023-03-20', 3),
 ('TUESDAY', '07:00:00', '20:00:00', '2023-03-20', 3),
 ('WEDNESDAY', '07:00:00', '20:00:00', '2023-03-20', 3),
 ('THURSDAY', '07:00:00', '20:00:00', '2023-03-20', 3),
 ('FRIDAY', '07:00:00', '22:00:00', '2023-03-20', 3),
 ('SATURDAY', '08:00:00', '18:00:00', '2023-03-20', 3),
 ('SUNDAY', '09:00:00', '16:00:00', '2023-03-20', 3),

 ('MONDAY', '05:00:00', '22:00:00', '2023-04-05', 4),
 ('TUESDAY', '05:00:00', '22:00:00', '2023-04-05', 4),
 ('WEDNESDAY', '05:00:00', '22:00:00', '2023-04-05', 4),
 ('THURSDAY', '05:00:00', '22:00:00', '2023-04-05', 4),
 ('FRIDAY', '05:00:00', '23:00:00', '2023-04-05', 4),
 ('SATURDAY', '06:00:00', '19:00:00', '2023-04-05', 4),
 ('SUNDAY', '07:00:00', '16:00:00', '2023-04-05', 4),

 ('MONDAY', '08:00:00', '20:00:00', '2023-05-10', 5),
 ('TUESDAY', '08:00:00', '20:00:00', '2023-05-10', 5),
 ('WEDNESDAY', '08:00:00', '20:00:00', '2023-05-10', 5),
 ('THURSDAY', '08:00:00', '20:00:00', '2023-05-10', 5),
 ('FRIDAY', '08:00:00', '22:00:00', '2023-05-10', 5),
 ('SATURDAY', '09:00:00', '18:00:00', '2023-05-10', 5),
 ('SUNDAY', '10:00:00', '16:00:00', '2023-05-10', 5),

 ('MONDAY', '09:00:00', '21:00:00', '2023-06-15', 6),
 ('TUESDAY', '09:00:00', '21:00:00', '2023-06-15', 6),
 ('WEDNESDAY', '09:00:00', '21:00:00', '2023-06-15', 6),
 ('THURSDAY', '09:00:00', '21:00:00', '2023-06-15', 6),
 ('FRIDAY', '09:00:00', '22:00:00', '2023-06-15', 6),
 ('SATURDAY', '10:00:00', '19:00:00', '2023-06-15', 6),
 ('SUNDAY', '11:00:00', '16:00:00', '2023-06-15', 6),

 ('MONDAY', '08:00:00', '20:00:00', '2023-07-01', 7),
 ('TUESDAY', '08:00:00', '20:00:00', '2023-07-01', 7),
 ('WEDNESDAY', '08:00:00', '20:00:00', '2023-07-01', 7),
 ('THURSDAY', '08:00:00', '20:00:00', '2023-07-01', 7),
 ('FRIDAY', '08:00:00', '22:00:00', '2023-07-01', 7),
 ('SATURDAY', '09:00:00', '18:00:00', '2023-07-01', 7),
 ('SUNDAY', '10:00:00', '16:00:00', '2023-07-01', 7),

 ('MONDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('TUESDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('WEDNESDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('THURSDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('FRIDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('SATURDAY', '00:00:00', '23:59:59', '2023-08-20', 8),
 ('SUNDAY', '00:00:00', '23:59:59', '2023-08-20', 8);

INSERT INTO disciplines (name, facility_id) VALUES
('Yoga', 1),
('Pilates', 1),
('Weight Training', 2),
('Cardio', 2),
('Zumba', 3),
('Personal Training', 3),
('Spin Class', 4),
('Boxing', 4),
('Dance Fitness', 5),
('Functional Training', 5),
('Meditation', 6),
('Aqua Aerobics', 6),
('CrossFit', 7),
('Kickboxing', 7),
('HIIT', 8),
('Martial Arts', 8);


INSERT INTO users (email, password, name, surname, created_at, phone_number, birthday, address, city, zip_code, image_id, type)
VALUES
    ('john.doe@example.com', '$2a$10$yUOKeoqmWJt/BwEP3f3LCee6hao3Iv9FysBbd9jNwY7AFFfmhW2Fu', 'John', 'Doe', '2023-01-01', '123-456-7890', '1990-05-15', '123 Main St', 'Springfield', '12345', NULL, 'User'),

    ('jane.smith@example.com', '$2a$10$yUOKeoqmWJt/BwEP3f3LCee6hao3Iv9FysBbd9jNwY7AFFfmhW2Fu', 'Jane', 'Smith', '2023-02-10', '987-654-3210', '1985-10-20', '456 Elm St', 'Shelbyville', '67890', NULL, 'User'),

    ('alice.johnson@example.com', '$2a$10$yUOKeoqmWJt/BwEP3f3LCee6hao3Iv9FysBbd9jNwY7AFFfmhW2Fu', 'Alice', 'Johnson', '2023-03-05', '555-555-5555', '1978-07-22', '789 Oak St', 'Capital City', '54321', NULL, 'User');

