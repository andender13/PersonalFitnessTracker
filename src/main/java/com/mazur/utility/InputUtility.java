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
        return scanner.nextLine().strip();
    }

    public String getNonBlankString() {
        while (true) {
            String string = getString();
            if (!string.isBlank()) {
                return string;
            }
            System.out.println("The string is blank!");
        }
    }

    public boolean confirm(String string) {
        while (true) {
            System.out.print(string);
            String choice = getString().strip();
            if (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("Yes")) {
                return true;
            } else if (choice.equalsIgnoreCase("n") || choice.equalsIgnoreCase("No")) {
                return false;
            }
            System.out.println("Wrong answer!");
        }
    }
}
