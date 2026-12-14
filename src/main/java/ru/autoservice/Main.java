package ru.autoservice;

import ru.autoservice.cli.ConsoleMenu;
import ru.autoservice.repository.inmemory.InMemoryCustomerRepository;
import ru.autoservice.repository.inmemory.InMemoryRepairOrderRepository;
import ru.autoservice.repository.inmemory.InMemoryVehicleRepository;
import ru.autoservice.service.AutoService;

import java.io.Console;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AutoService service = new AutoService(
                new InMemoryCustomerRepository(),
                new InMemoryVehicleRepository(),
                new InMemoryRepairOrderRepository()
        );

        Console console = System.console();
        Scanner input = console == null
                ? new Scanner(System.in, StandardCharsets.UTF_8)
                : new Scanner(console.reader());
        PrintStream output = console == null
                ? new PrintStream(System.out, true, StandardCharsets.UTF_8)
                : System.out;
        new ConsoleMenu(service, input, output).run();
    }
}
