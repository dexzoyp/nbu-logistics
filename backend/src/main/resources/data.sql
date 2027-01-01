INSERT INTO `logistics_demo`.`company` (`address`, `email`, `name`)
VALUES ( 'Berlin, okolovrastno shose', 'geopost@example.com', 'GeoPost');

INSERT INTO `logistics_demo`.`company_partner` (`company_id`, `id`, `email`, `name`, `phone`)
VALUES ( '1', '1', 'speedy@example.com', 'Speedy','+3591234567');

INSERT INTO `logistics_demo`.`company_partner` (`company_id`, `id`, `email`, `name`, `phone`)
VALUES ( '1', '2', 'dpdromania@example.com', 'DPD_Romania','+131234567');

INSERT INTO `logistics_demo`.`company_partner` (`company_id`, `id`, `email`, `name`, `phone`)
VALUES ( '1', '3', 'dpdBerlin@example.com', 'DPD_Berlin','+251234567');


INSERT INTO `logistics_demo`.`office`
(`registration_date`, `company_id`, `id`, `address`, `email`, `name`, `phone`)
VALUES
    ('2025-01-10', 1, 1, 'Alexanderplatz 5, Berlin, Germany', 'berlin@dpd.example', 'DPD Berlin Central', '+49301234567'),
    ('2025-02-15', 1, 2, 'Marienplatz 8, Munich, Germany', 'munich@dpd.example', 'DPD Munich Office', '+49891234567'),
    ('2025-03-20', 1, 3, 'Hauptbahnhof 12, Hamburg, Germany', 'hamburg@dpd.example', 'DPD Hamburg Office', '+49401234567');


INSERT INTO `logistics_demo`.`employee`
(`registration_date`, `id`, `office_id`, `email`, `first_name`, `last_name`, `password`, `username`, `employee_role`, `gender`)
VALUES
    ('2026-01-10', 1, 1, 'ivan.petrov@example.com', 'Ivan', 'Petrov', '$2a$10$exampleHash1', 'ivan_petrov', 'courier', 'male'),
    ('2026-01-12', 2, 1, 'maria.ivanova@example.com', 'Maria', 'Ivanova', '$2a$10$exampleHash2', 'maria_ivanova', 'office_employee', 'female'),
    ('2026-01-15', 3, 2, 'georgi.dimitrov@example.com', 'Georgi', 'Dimitrov', '$2a$10$exampleHash3', 'georgi_dimitrov', 'courier', 'male');


INSERT INTO `logistics_demo`.`customer`
(`registration_date`, `id`, `email`, `first_name`, `last_name`, `password`, `username`, `gender`)
VALUES
    ('2026-01-10', 1, 'ivan.petrov@example.com', 'Ivan', 'Petrov', '$2a$10$exampleHash1', 'ivan_petrov', 'male'),
    ('2026-01-12', 2, 'maria.ivanova@example.com', 'Maria', 'Ivanova', '$2a$10$exampleHash2', 'maria_ivanova', 'female'),
    ('2026-01-15', 3, 'georgi.dimitrov@example.com', 'Georgi', 'Dimitrov', '$2a$10$exampleHash3', 'georgi_dimitrov', 'male'),
    ('2026-02-01', 4, 'petar.stoyanov@example.com', 'Petar', 'Stoyanov', '$2a$10$exampleHash4', 'petar_stoyanov', 'male'),
    ('2026-02-05', 5, 'elena.georgieva@example.com', 'Elena', 'Georgieva', '$2a$10$exampleHash5', 'elena_georgieva', 'female'),
    ('2026-02-10', 6, 'nikolay.ivanov@example.com', 'Nikolay', 'Ivanov', '$2a$10$exampleHash6', 'nikolay_ivanov', 'male'),
    ('2026-02-15', 7, 'desislava.petrova@example.com', 'Desislava', 'Petrova', '$2a$10$exampleHash7', 'desislava_petrova', 'female'),
    ('2026-03-01', 8, 'stefan.nikolov@example.com', 'Stefan', 'Nikolov', '$2a$10$exampleHash8', 'stefan_nikolov', 'male');


INSERT INTO `logistics_demo`.`parcel`
(`price`, `registration_date`, `weight`, `id`, `recipient_id`, `registrator_id`, `sender_id`, `delivery_address`, `pickup_address`, `delivery_type`, `pickup_type`, `status`)
VALUES
    (12.50, '2026-01-10', 1.20, 1, 1, 1, 2, 'Sofia, Vitosha Blvd. 15', 'Sofia, Tsarigradsko Shose 25', 'address', 'office', 'registered'),
    (18.00, '2026-01-12', 2.50, 2, 2, 2, 1, 'Plovdiv, Main Street 10', 'Sofia, Bulgaria Blvd. 40', 'office', 'address', 'dispatched'),
    (9.90, '2026-01-15', 0.80, 3, 3, 1, 4, 'Varna, Knyaz Boris I 22', 'Varna, Vladislav Varnenchik 5', 'address', 'office', 'delivered'),
    (25.00, '2026-01-18', 5.00, 4, 4, 3, 5, 'Burgas, Aleksandrovska 30', 'Sofia, Hristo Botev Blvd. 12', 'office', 'office', 'received'),
    (14.50, '2026-01-20', 1.75, 5, 5, 2, 3, 'Stara Zagora, Tsar Simeon Veliki 80', 'Plovdiv, Ruski Blvd. 18', 'address', 'address', 'registered'),
    (32.00, '2026-01-22', 8.00, 6, 6, 1, 7, 'Ruse, Aleksandrovska 45', 'Ruse, Borisova 10', 'office', 'office', 'dispatched'),
    (11.00, '2026-01-25', 1.00, 7, 7, 3, 8, 'Pleven, Doyran 12', 'Sofia, Mladost 1', 'address', 'office', 'delivered'),
    (21.50, '2026-01-28', 3.20, 8, 8, 2, 6, 'Veliko Tarnovo, Nezavisimost 20', 'Gabrovo, Orlovska 15', 'office', 'address', 'received'),
    (16.00, '2026-02-01', 2.00, 9, 1, 1, 3, 'Sofia, Studentski Grad 8', 'Plovdiv, Kapana 4', 'office', 'office', 'registered'),
    (27.50, '2026-02-03', 6.50, 10, 2, 2, 4, 'Varna, Chataldzha 14', 'Burgas, Lazur 21', 'address', 'address', 'dispatched'),
    (8.50, '2026-02-05', 0.50, 11, 3, 3, 5, 'Sofia, Oborishte 33', 'Sofia, Lozenets 17', 'office', 'office', 'delivered'),
    (19.00, '2026-02-08', 2.80, 12, 4, 1, 6, 'Plovdiv, Maritsa Blvd. 6', 'Stara Zagora, General Gurko 9', 'address', 'office', 'received'),
    (35.00, '2026-02-10', 10.00, 13, 5, 2, 7, 'Burgas, Slaveykov 50', 'Sofia, Lyulin 5', 'office', 'address', 'registered'),
    (13.50, '2026-02-12', 1.40, 14, 6, 3, 8, 'Ruse, Tsar Osvoboditel 11', 'Varna, Levski 23', 'address', 'office', 'dispatched'),
    (22.00, '2026-02-15', 4.00, 15, 7, 1, 1, 'Pernik, Krakra 7', 'Sofia, Nadezhda 12', 'office', 'address', 'delivered'),
    (10.50, '2026-02-18', 0.90, 16, 8, 2, 2, 'Shumen, Slavyanski 19', 'Shumen, Trakia 4', 'address', 'office', 'received'),
    (29.00, '2026-02-20', 7.20, 17, 1, 3, 4, 'Sofia, Mladost 4', 'Plovdiv, Trakia 100', 'office', 'office', 'registered'),
    (15.00, '2026-02-22', 1.60, 18, 2, 1, 5, 'Stara Zagora, Hristo Botev 25', 'Sofia, Ivan Vazov 30', 'address', 'address', 'dispatched'),
    (24.50, '2026-02-25', 4.80, 19, 3, 2, 6, 'Varna, Bratya Shkorpil 9', 'Burgas, Izgrev 16', 'office', 'office', 'delivered'),
    (17.50, '2026-02-28', 2.30, 20, 4, 3, 7, 'Sofia, Geo Milev 42', 'Pleven, Center 8', 'address', 'address', 'received');