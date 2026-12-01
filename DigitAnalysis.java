import java.util.Scanner;

public class DigitAnalysis {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            if (!input.hasNext()) {
                System.err.println("Expected a positive integer.");
                return;
            }
            String number = input.next();
            boolean nonzero = false;
            int count = 0;
            long sum = 0;
            for (int i = 0; i < number.length(); i++) {
                char symbol = number.charAt(i);
                if (symbol < '0' || symbol > '9') {
                    System.err.println("Expected a positive integer.");
                    return;
                }
                int digit = symbol - '0';
                if (digit != 0) {
                    nonzero = true;
                }
                if (digit > 5) {
                    count++;
                    sum += digit;
                }
            }
            if (!nonzero) {
                System.err.println("Expected a positive integer.");
            } else if (count == 0) {
                System.out.println("No digits greater than 5.");
            } else {
                System.out.printf("Count: %d; sum: %d%n", count, sum);
            }
        }
    }
}
