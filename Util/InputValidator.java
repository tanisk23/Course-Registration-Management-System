package Util;

import java.util.Scanner;

public class InputValidator {

    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input.trim());
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    public static String readString(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    public static boolean isValidEmail(String email) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }

    public static String readEmail(Scanner sc) {

        while (true) {

            String email = readString(sc, "Enter Email: ");

            if (isValidEmail(email)) {
                return email;
            }

            System.out.println("Please enter a valid email!");
        }
    }
}
