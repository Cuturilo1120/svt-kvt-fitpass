DROP SCHEMA IF EXISTS fitpass_db;
CREATE SCHEMA fitpass_db DEFAULT CHARACTER SET utf8;
USE fitpass_db;

INSERT INTO users (type, address, birthday, city, created_at, email, name, password, phone_number, surname, zip_code, image_id)
VALUES
    ('USER', '123 Main Street', '1990-05-15', 'San Francisco', '2023-01-15', 'user@example.com', 'John', '$2a$12$Erd2V8nWIpwtSh9XzGxB6euJ.nAblKHlcmcvCL9kVO86AsxOkB8A6', '123-456-7890', 'Doe', '94102', null),
    ('ADMIN', '456 Elm Street', '1985-10-25', 'New York', '2023-01-20', 'admin@example.com', 'Jane', '$2a$12$X78K6YctrBBBvKNDJME4KeA1AmFAbh7qkoPM.FnV/PTS1.Vf4nVDq', '987-654-3210', 'Smith', '10001', null);


INSERT INTO facilities (active, address, city, created_at, description, name, total_rating)
VALUES
    (1, '321 Pine Boulevard', 'San Francisco', '2023-04-05', 'CrossFit gym focused on functional fitness training', 'CrossFit Central', 4.6),
    (1, '456 Oak Street', 'Los Angeles', '2023-05-10', 'Modern fitness center with state-of-the-art equipment', 'Fitness Plus', 4.8),
    (1, '789 Maple Avenue', 'New York', '2023-06-15', 'Premium yoga studio offering various classes', 'Zen Yoga Studio', 4.5),
    (1, '111 Chestnut Lane', 'Chicago', '2023-07-20', 'Family-friendly fitness club with indoor and outdoor facilities', 'Active Life Fitness', 4.3),
    (1, '222 Elm Street', 'Miami', '2023-08-25', 'High-intensity interval training center for athletes', 'HIIT Zone', 4.7);



INSERT INTO manages (end_date, start_date, facility_id, user_id)
VALUES
    ('2024-12-31', '2024-01-01', 1, 1),
    ('2024-12-31', '2024-01-01', 2, 1),
    ('2024-12-31', '2024-01-01', 3, 1),
    ('2024-12-31', '2024-01-01', 4, 1),
    ('2024-12-31', '2024-01-01', 5, 1);


INSERT INTO work_days (day_of_week, from_time, until_time, valid_from, facility_id)
VALUES
    ('MONDAY', '08:00:00', '18:00:00', '2024-01-01', 1),
    ('TUESDAY', '08:00:00', '18:00:00', '2024-01-01', 1),
    ('WEDNESDAY', '08:00:00', '18:00:00', '2024-01-01', 1),
    ('THURSDAY', '08:00:00', '18:00:00', '2024-01-01', 1),
    ('FRIDAY', '08:00:00', '18:00:00', '2024-01-01', 1),
    ('SATURDAY', '10:00:00', '14:00:00', '2024-01-01', 1),
    ('SUNDAY', '10:00:00', '14:00:00', '2024-01-01', 1),

    ('MONDAY', '09:00:00', '19:00:00', '2024-01-01', 2),
    ('TUESDAY', '09:00:00', '19:00:00', '2024-01-01', 2),
    ('WEDNESDAY', '09:00:00', '19:00:00', '2024-01-01', 2),
    ('THURSDAY', '09:00:00', '19:00:00', '2024-01-01', 2),
    ('FRIDAY', '09:00:00', '19:00:00', '2024-01-01', 2),
    ('SATURDAY', '08:00:00', '12:00:00', '2024-01-01', 2),
    ('SUNDAY', '08:00:00', '12:00:00', '2024-01-01', 2),

    ('MONDAY', '07:00:00', '17:00:00', '2024-01-01', 3),
    ('TUESDAY', '07:00:00', '17:00:00', '2024-01-01', 3),
    ('WEDNESDAY', '07:00:00', '17:00:00', '2024-01-01', 3),
    ('THURSDAY', '07:00:00', '17:00:00', '2024-01-01', 3),
    ('FRIDAY', '07:00:00', '17:00:00', '2024-01-01', 3),
    ('SATURDAY', '08:00:00', '13:00:00', '2024-01-01', 3),
    ('SUNDAY', '08:00:00', '13:00:00', '2024-01-01', 3),

    ('MONDAY', '10:00:00', '20:00:00', '2024-01-01', 4),
    ('TUESDAY', '10:00:00', '20:00:00', '2024-01-01', 4),
    ('WEDNESDAY', '10:00:00', '20:00:00', '2024-01-01', 4),
    ('THURSDAY', '10:00:00', '20:00:00', '2024-01-01', 4),
    ('FRIDAY', '10:00:00', '20:00:00', '2024-01-01', 4),
    ('SATURDAY', '09:00:00', '15:00:00', '2024-01-01', 4),
    ('SUNDAY', '09:00:00', '15:00:00', '2024-01-01', 4),

    ('MONDAY', '06:00:00', '16:00:00', '2024-01-01', 5),
    ('TUESDAY', '06:00:00', '16:00:00', '2024-01-01', 5),
    ('WEDNESDAY', '06:00:00', '16:00:00', '2024-01-01', 5),
    ('THURSDAY', '06:00:00', '16:00:00', '2024-01-01', 5),
    ('FRIDAY', '06:00:00', '16:00:00', '2024-01-01', 5),
    ('SATURDAY', '07:00:00', '11:00:00', '2024-01-01', 5),
    ('SUNDAY', '07:00:00', '11:00:00', '2024-01-01', 5);

INSERT INTO disciplines (name, facility_id) VALUES
                                                ('Weightlifting', 1),
                                                ('Cardio', 1),
                                                ('Yoga', 2),
                                                ('CrossFit', 2),
                                                ('Pilates', 3),
                                                ('Swimming', 3),
                                                ('Martial Arts', 4),
                                                ('Boxing', 4),
                                                ('Cycling', 5),
                                                ('Functional Training', 5);
