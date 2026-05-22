package gtrd.nb.rublov.io;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;
import static java.nio.file.StandardOpenOption.WRITE;

public final class Main {
    private static final Path OUTPUT_LOG = Path.of("logs", "system-out.txt");

    private Main() {
    }

    public static void main(String... args) throws IOException {
        Locale.setDefault(Locale.US);
        runWithOutputLog();
    }

    private static void runWithOutputLog() throws IOException {
        Path absolutePath = OUTPUT_LOG.toAbsolutePath().normalize();
        Path parent = absolutePath.getParent();

        if (parent != null)
            Files.createDirectories(parent);

        PrintStream console = System.out;

        try (OutputStream file = new BufferedOutputStream(Files.newOutputStream(absolutePath, CREATE, TRUNCATE_EXISTING, WRITE));
             PrintStream output = new PrintStream(new TeeOutput(console, file), true, StandardCharsets.UTF_8);
             Scanner scanner = new Scanner(System.in)) {
            System.setOut(output);
            runMenu(scanner);
        } finally {
            System.setOut(console);
        }
    }

    private static void runMenu(Scanner scanner) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1 -> runQuadraticEquation(scanner);
                case 2 -> runPointQuadrant(scanner);
                case 3 -> runEvenTwoDigitNumber(scanner);
                case 4 -> runVariantTenFunction(scanner);
                case 5 -> runMonthDays(scanner);
                case 0 -> running = false;
                default -> System.out.println("Невідомий пункт меню.");
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("Лабораторна робота 2. Варіант 10");
        System.out.println("1 - Розв'язати квадратне рівняння");
        System.out.println("2 - Визначити квадрант точки");
        System.out.println("3 - Перевірити двозначне парне число");
        System.out.println("4 - Обчислити f(x) для варіанту 10");
        System.out.println("5 - Визначити кількість днів у місяці");
        System.out.println("0 - Завершити роботу");
    }

    private static void runQuadraticEquation(Scanner scanner) {
        QuadraticEquation.Coefficients coefficients = new QuadraticEquation.Coefficients(
                readDouble(scanner, "a = "),
                readDouble(scanner, "b = "),
                readDouble(scanner, "c = ")
        );

        System.out.println(QuadraticEquation.solve(coefficients).description());
    }

    private static void runPointQuadrant(Scanner scanner) {
        PointQuadrant.Point point = new PointQuadrant.Point(
                readDouble(scanner, "x = "),
                readDouble(scanner, "y = ")
        );

        System.out.println(PointQuadrant.define(point).description());
    }

    private static void runEvenTwoDigitNumber(Scanner scanner) {
        int number = readInt(scanner, "Число = ");
        String result = EvenTwoDigitNumber.check(number)
                ? "Число є двозначним і парним."
                : "Число не є одночасно двозначним і парним.";

        System.out.println(result);
    }

    private static void runVariantTenFunction(Scanner scanner) {
        double x = readDouble(scanner, "x = ");
        double value = VariantTenFunction.calculate(x);

        System.out.println("f(x) = " + DecimalText.fixed(value));
    }

    private static void runMonthDays(Scanner scanner) {
        int month = readInt(scanner, "Номер місяця = ");

        try {
            System.out.println("Кількість днів: " + MonthDays.count(month));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        try {
            System.out.print(prompt);
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            throw new IllegalArgumentException("Не є валідним числом: " + prompt);
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        try {
            System.out.print(prompt);
            return Double.parseDouble(scanner.next().replace(',', '.'));
        } catch (InputMismatchException e) {
            throw new IllegalArgumentException("Не є валідним числом: " + prompt);
        }
    }
}
