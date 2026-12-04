package com.mazur.utility;

import java.util.Scanner;

public class InputUtility {
    private final Scanner scanner = new Scanner(System.in);

    public int getInt() {
        while (true) {
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;
            }
            System.err.println("Its not integer!");
            scanner.nextLine();
        }

    }

    public int getIntInRange(int min, int max) {
        while (true) {
            int number = getInt();
            if (number < min || number > max) {
                System.err.println("Wrong number!");
                continue;
            }
            return number;
        }
    }

    public String getString() {
        while (true) {
            String string = scanner.nextLine();
            if (string.isBlank()) {
                System.err.println("String is blank.Try again!");
            } else {
                return string;
            }
        }
    }

}
