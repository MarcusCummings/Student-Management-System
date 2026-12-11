package com.gisma.sms.util;

import java.util.Scanner;

public class InputHelper implements AutoCloseable {
    private final Scanner scanner = new Scanner(System.in);

    public String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    public String readOptional(String prompt, String current) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? current : value;
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.printf("Enter a whole number between %d and %d.%n", min, max);
        }
    }

    public double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.printf("Enter a number between %.0f and %.0f.%n", min, max);
        }
    }

    public double readOptionalDouble(String prompt, double current, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (text.isEmpty()) return current;
            try {
                double value = Double.parseDouble(text);
                if (Double.isFinite(value) && value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.printf("Enter a number between %.0f and %.0f, or press Enter to keep the current value.%n", min, max);
        }
    }

    @Override
    public void close() {
        scanner.close();
    }
}
