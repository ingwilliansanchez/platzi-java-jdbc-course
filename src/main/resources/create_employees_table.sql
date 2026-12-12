CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone_number VARCHAR(20),
    salary DECIMAL(10, 2) NOT NULL
);

INSERT INTO employees (first_name, last_name, email, phone_number, salary)
VALUES
    ('Ana', 'García', 'ana.garcia@example.com', '+34 600 123 456', 35000.00),
    ('Luis', 'Martínez', 'luis.martinez@example.com', '+34 611 234 567', 42000.50),
    ('María', 'López', 'maria.lopez@example.com', '+34 622 345 678', 38750.75),
    ('Carlos', 'Sánchez', 'carlos.sanchez@example.com', '+34 633 456 789', 46000.00),
    ('Sofía', 'Ramírez', 'sofia.ramirez@example.com', '+34 644 567 890', 39500.25);
commit;