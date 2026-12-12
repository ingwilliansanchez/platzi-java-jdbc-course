package com.javase.sqlanddatabase.main;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.javase.sqlanddatabase.model.Employee;
import com.javase.sqlanddatabase.repository.EmployeeRepository;
import com.javase.sqlanddatabase.repository.Repository;

public class Main {
    public static void main(String[] args) {
        Repository<Employee> employeeRepository = new EmployeeRepository();

        System.out.println("Bienvenido al sistema de gestión de empleados.");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                showMenu();
                int option = readInt(scanner, "Selecciona una opción: ");

                try {
                    switch (option) {
                        case 1 -> listEmployees(employeeRepository);
                        case 2 -> findEmployee(scanner, employeeRepository);
                        case 3 -> addEmployee(scanner, employeeRepository);
                        case 4 -> updateEmployee(scanner, employeeRepository);
                        case 5 -> deleteEmployee(scanner, employeeRepository);
                        case 0 -> {
                            running = false;
                            System.out.println("Hasta luego.");
                        }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (SQLException e) {
                    System.err.println("Error al acceder a la base de datos: " + e.getMessage());
                }
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Gestión de empleados ===");
        System.out.println("1. Listar empleados");
        System.out.println("2. Buscar empleado por ID");
        System.out.println("3. Agregar empleado");
        System.out.println("4. Actualizar empleado");
        System.out.println("5. Eliminar empleado");
        System.out.println("0. Salir");
    }

    private static void listEmployees(Repository<Employee> repository) throws SQLException {
        List<Employee> employees = repository.findAll();
        if (employees.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        employees.forEach(System.out::println);
    }

    private static void findEmployee(Scanner scanner, Repository<Employee> repository) throws SQLException {
        int id = readPositiveInt(scanner, "ID del empleado: ");
        Employee employee = repository.findById(id);
        if (employee == null) {
            System.out.println("No se encontró un empleado con ese ID.");
        } else {
            System.out.println(employee);
        }
    }

    private static void addEmployee(Scanner scanner, Repository<Employee> repository) throws SQLException {
        Employee employee = new Employee();
        readEmployeeFields(scanner, employee);
        repository.save(employee);
        System.out.println("Empleado agregado correctamente.");
    }

    private static void updateEmployee(Scanner scanner, Repository<Employee> repository) throws SQLException {
        int id = readPositiveInt(scanner, "ID del empleado que deseas actualizar: ");
        Employee employee = repository.findById(id);
        if (employee == null) {
            System.out.println("No se encontró un empleado con ese ID.");
            return;
        }

        System.out.println("Datos actuales: " + employee);
        readEmployeeFields(scanner, employee);
        repository.save(employee);
        System.out.println("Empleado actualizado correctamente.");
    }

    private static void deleteEmployee(Scanner scanner, Repository<Employee> repository) throws SQLException {
        int id = readPositiveInt(scanner, "ID del empleado que deseas eliminar: ");
        Employee employee = repository.findById(id);
        if (employee == null) {
            System.out.println("No se encontró un empleado con ese ID.");
            return;
        }

        System.out.println("Empleado seleccionado: " + employee);
        String confirmation = readRequired(scanner, "¿Confirmas la eliminación? (s/n): ");
        if (confirmation.equalsIgnoreCase("s") || confirmation.equalsIgnoreCase("si")) {
            repository.delete(id);
            System.out.println("Empleado eliminado correctamente.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    private static void readEmployeeFields(Scanner scanner, Employee employee) {
        employee.setFirstName(readRequired(scanner, "Nombre: "));
        employee.setLastName(readRequired(scanner, "Apellido: "));
        employee.setEmail(readRequired(scanner, "Email: "));
        employee.setPhoneNumber(readOptional(scanner, "Teléfono (opcional): "));
        employee.setSalary(readSalary(scanner));
    }

    private static String readOptional(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    private static String readRequired(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("El valor no puede estar vacío.");
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Ingresa un número mayor que cero.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    private static float readSalary(Scanner scanner) {
        while (true) {
            System.out.print("Salario: ");
            try {
                float salary = Float.parseFloat(scanner.nextLine().trim());
                if (Float.isFinite(salary) && salary >= 0) {
                    return salary;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un salario numérico válido, igual o mayor que cero.");
                continue;
            }
            System.out.println("Ingresa un salario numérico válido, igual o mayor que cero.");
        }
    }
}
