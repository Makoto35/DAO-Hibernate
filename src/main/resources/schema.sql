-- Создание таблицы PERSONS
CREATE TABLE IF NOT EXISTS PERSONS
(
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    phone_number VARCHAR(15),
    city_of_living VARCHAR(50),
    PRIMARY KEY (name,surname,age)
    );

-- Вставка тестовых данных
INSERT INTO PERSONS (name, surname, age, phone_number, city_of_living)
VALUES ('Иван', 'Иванов', 30, '123-456', 'Moscow'),
       ('Петр', 'Петров', 25, '987-654', 'Saint Petersburg'),
       ('Анна', 'Сидорова', 28, '555-123', 'Moscow'),
       ('Мария', 'Кузнецова', 35, '777-888', 'Kazan'),
       ('Алексей', 'Смирнов', 27, '111-222', 'Moscow'),
       ('Елена', 'Попова', 31, '333-444', 'Saint Petersburg');