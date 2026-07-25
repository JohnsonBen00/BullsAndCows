package bullscows;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Please, enter the secret code's length:");
        Scanner input = new Scanner(System.in);
        String length = input.nextLine();

        if (!length.matches("\\d+")) {
            System.out.printf("Error: \"%s\" isn't a valid number.\n", length);
            return;
        }

        int num = Integer.parseInt(length);

        if (num <= 0) {
            System.out.println("error");
            return;
        }

        System.out.println("Input the number of possible symbols in the code:");
        String symbolsInput = input.nextLine();

        if (!symbolsInput.matches("\\d+")) {
            System.out.printf("Error: \"%s\" isn't a valid number.\n", symbolsInput);
            return;
        }

        int symbols = Integer.parseInt(symbolsInput);

        if (symbols < 0) {
            System.out.println("error");
            return;
        }

        if (symbols > 36) {
            System.out.println("Error: maximum number of possible symbols in the code is 36 (0-9, a-z).");
            return;
        }

        if (num > symbols) {
            System.out.printf(
                    "Error: it's not possible to generate a code with a length of %d with %d unique symbols.\n",
                    num, symbols
            );
            return;
        }

        String allSymbols = "0123456789abcdefghijklmnopqrstuvwxyz";
        String allowed = allSymbols.substring(0,symbols);

        StringBuilder mask = new StringBuilder();
        for (int i = 0; i < num; i++) mask.append('*');

        String range;
        if (symbols <= 10) {
            range = String.format("0-%c", allSymbols.charAt(symbols - 1));
        } else {
            range = String.format("0-9, a-%c", allSymbols.charAt(symbols - 1));
        }

        System.out.printf("The secret is prepared: %s (%s).\n", mask, range);

        System.out.println("Okay, let's start the game!");

        StringBuilder code = new StringBuilder();
        Random random = new Random();

        while (code.length() < num) {
            char ch = allowed.charAt(random.nextInt(symbols));
            if (code.indexOf(String.valueOf(ch)) == -1) {
                code.append(ch);
            }
        }
        gameOne(code);
    }
    public static void gameOne(StringBuilder sb) {
        Scanner input = new Scanner(System.in);
        String secret =  sb.toString();
        int length = sb.length();

        int[] secretDigits = new int[length];   // create int array

        for (int i = 0; i < length; i++) {
            secretDigits[i] = Character.getNumericValue(sb.charAt(i));
        }

        int turn = 1;

        while (true) {
            System.out.println("Turn " + turn + ":");
            String guessStr = input.next();

            if (guessStr.length() != length) {
                System.out.println("Invalid guess length.");
                continue;
            }

            int[] guessDigits = new int[length];
            for (int i = 0; i < length; i++) {
                guessDigits[i] = Character.getNumericValue(guessStr.charAt(i));
            }


            int bulls = 0;
            int cows = 0;

            // Count bulls
            for (int i = 0; i < length; i++) {
                if (guessDigits[i] == secretDigits[i]) {
                    bulls++;
                }
            }

            // Count cows
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < length; j++) {
                    if (i != j && guessDigits[i] == secretDigits[j]) {
                        cows++;
                    }
                }
            }

            if (bulls == 0 && cows == 0) {
                System.out.println("Grade: None");
            } else if (bulls > 0 && cows > 0) {
                System.out.println("Grade: " + bulls + " bull" + (bulls == 1 ? "" : "s")
                        + " and " + cows + " cow" + (cows == 1 ? "" : "s"));
            } else if (bulls > 0) {
                System.out.println("Grade: " + bulls + " bull" + (bulls == 1 ? "" : "s"));
            } else {
                System.out.println("Grade: " + cows + " cow" + (cows == 1 ? "" : "s"));
            }

            if (bulls == length) {
                System.out.println("Grade: " + length + " bulls");
                System.out.println("Congratulations! You guessed the secret code.");
                break;
            }
            turn++;
        }
    }
}
