package ru.autoservice.cli;

import ru.autoservice.domain.Customer;
import ru.autoservice.domain.OrderStatus;
import ru.autoservice.domain.RepairOrder;
import ru.autoservice.domain.Vehicle;
import ru.autoservice.service.AutoService;

import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ConsoleMenu {
    private final AutoService service;
    private final Scanner input;
    private final PrintStream output;
    private final Map<String, MenuCommand> commands = new LinkedHashMap<>();
    private boolean running;

    public ConsoleMenu(AutoService service, Scanner input, PrintStream output) {
        this.service = service;
        this.input = input;
        this.output = output;

        commands.put("1", new MenuCommand("Добавить клиента", this::addCustomer));
        commands.put("2", new MenuCommand("Добавить автомобиль", this::addVehicle));
        commands.put("3", new MenuCommand("Открыть заказ на ремонт", this::openOrder));
        commands.put("4", new MenuCommand("Начать ремонт", this::startRepair));
        commands.put("5", new MenuCommand("Завершить ремонт", this::completeRepair));
        commands.put("6", new MenuCommand("Показать историю по автомобилю", this::showHistory));
        commands.put("7", new MenuCommand("Показать клиентов", this::showCustomers));
        commands.put("8", new MenuCommand("Показать автомобили", this::showVehicles));
        commands.put("help", new MenuCommand("Показать меню", this::printMenu));
        commands.put("0", new MenuCommand("Выйти", () -> running = false));
    }

    public void run() {
        output.println("AutoService | Учёт заказов на ремонт");
        printMenu();
        running = true;

        while (running) {
            try {
                String selection = readLine("> ");
                if (selection.isEmpty()) {
                    continue;
                }

                MenuCommand command = commands.get(selection);
                if (command == null) {
                    output.println("Неизвестная команда. Введите help, чтобы посмотреть меню.");
                    continue;
                }
                command.action().run();
            } catch (NoSuchElementException endOfInput) {
                return;
            } catch (IllegalArgumentException | IllegalStateException error) {
                output.println("Ошибка: " + error.getMessage());
            }
        }
    }

    private void printMenu() {
        commands.forEach((key, command) -> output.printf("%s. %s%n", key, command.label()));
    }

    private void addCustomer() {
        String name = readLine("Имя клиента: ");
        String phone = readLine("Телефон: ");
        Customer customer = service.registerCustomer(name, phone);
        output.printf("Клиент №%d добавлен: %s%n", customer.id(), customer.name());
    }

    private void addVehicle() {
        long customerId = readId("ID клиента: ");
        String brand = readLine("Марка: ");
        String model = readLine("Модель: ");
        String plate = readLine("Госномер: ");
        Vehicle vehicle = service.registerVehicle(customerId, brand, model, plate);
        output.printf("Автомобиль №%d добавлен: %s %s, %s%n",
                vehicle.id(), vehicle.brand(), vehicle.model(), vehicle.plate());
    }

    private void openOrder() {
        long vehicleId = readId("ID автомобиля: ");
        String description = readLine("Что нужно сделать: ");
        RepairOrder order = service.openOrder(vehicleId, description);
        output.printf("Заказ №%d создан%n", order.id());
    }

    private void startRepair() {
        long orderId = readId("ID заказа: ");
        service.startRepair(orderId);
        output.printf("Заказ №%d в работе%n", orderId);
    }

    private void completeRepair() {
        long orderId = readId("ID заказа: ");
        service.completeRepair(orderId);
        output.printf("Заказ №%d завершён%n", orderId);
    }

    private void showHistory() {
        long vehicleId = readId("ID автомобиля: ");
        List<RepairOrder> orders = service.repairHistory(vehicleId);
        if (orders.isEmpty()) {
            output.println("Для этого автомобиля пока нет заказов.");
            return;
        }
        for (RepairOrder order : orders) {
            output.printf("№%d | %s | %s%n", order.id(), statusLabel(order.status()), order.description());
        }
    }

    private void showCustomers() {
        List<Customer> customers = service.listCustomers();
        if (customers.isEmpty()) {
            output.println("Клиентов пока нет.");
            return;
        }
        for (Customer customer : customers) {
            output.printf("№%d | %s | %s%n", customer.id(), customer.name(), customer.phone());
        }
    }

    private void showVehicles() {
        List<Vehicle> vehicles = service.listVehicles();
        if (vehicles.isEmpty()) {
            output.println("Автомобилей пока нет.");
            return;
        }
        for (Vehicle vehicle : vehicles) {
            output.printf("№%d | %s %s | %s | клиент №%d%n",
                    vehicle.id(), vehicle.brand(), vehicle.model(), vehicle.plate(), vehicle.customerId());
        }
    }

    private long readId(String prompt) {
        try {
            long id = Long.parseLong(readLine(prompt));
            if (id > 0) {
                return id;
            }
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Введите положительный целочисленный ID", error);
        }
        throw new IllegalArgumentException("Введите положительный целочисленный ID");
    }

    private String readLine(String prompt) {
        output.print(prompt);
        output.flush();
        return input.nextLine().strip();
    }

    private String statusLabel(OrderStatus status) {
        return switch (status) {
            case NEW -> "Создан";
            case IN_PROGRESS -> "В работе";
            case COMPLETED -> "Завершён";
        };
    }

    private record MenuCommand(String label, Runnable action) {
    }
}
