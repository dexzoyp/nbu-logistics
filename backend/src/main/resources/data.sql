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


