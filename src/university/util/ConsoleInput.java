package university.util;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine() {
        return scanner.nextLine();
    }

    public int readInt() {
        while (true) {
            String text = scanner.nextLine().trim();
            try {
              return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.print("[ERROR] Please enter a whole number: ");
            }
        }
    }

    public double readDouble() {
        while (true) {
            String text = scanner.nextLine().trim();
            try {
                return Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.print("[ERROR] Please enter a valid amount: ");
            }
        }
    }
}