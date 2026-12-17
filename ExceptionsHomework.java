import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionsHomeworkAlt {

    static class FirstException extends Exception {}
    static class SecondException extends Exception {}
    static class ThirdException extends Exception {}

    // 1. Reciprocal of an integer; throws if 0
    public static void task1(Scanner scanner) {
        try {
            int n = scanner.nextInt();
            if (n == 0) {
                throw new ArithmeticException("Zero has no reciprocal");
            }
            System.out.println("Reciprocal: " + (1.0 / n));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
    }

    // 2. Sum of an integer array; throws on non-integer input
    public static void task2(Scanner scanner) {
        try {
            int length = scanner.nextInt();
            int[] arr = new int[length];
            int total = 0;

            for (int idx = 0; idx < arr.length; idx++) {
                arr[idx] = scanner.nextInt();
                total += arr[idx];
            }
            System.out.println("Total sum: " + total);
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only.");
        }
    }

    // 3. Divide two numbers; throws if divisor is 0
    public static void task3(Scanner scanner) {
        try {
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();

            if (b == 0.0) {
                throw new ArithmeticException("Division by zero");
            }
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Second number cannot be zero.");
        }
    }

    // 4. Print file contents; throws/handles missing or unreadable file
    public static void task4(Scanner scanner) {
        String path = scanner.next();
        try (Scanner reader = new Scanner(new File(path))) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not open file '" + path + "'.");
        }
    }

    // 5. Square root of an integer; invalid/negative -> "Invalid number", finally -> "Good bye"
    public static void task5(Scanner scanner) {
        try {
            int value = scanner.nextInt();
            if (value < 0) {
                throw new IllegalArgumentException("Negative value");
            }
            System.out.println("Square root: " + Math.sqrt(value));
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }

    // 6. Helper throwing one of three custom exceptions
    private static void triggerCustomException(int code)
            throws FirstException, SecondException, ThirdException {
        switch (code) {
            case 1 -> throw new FirstException();
            case 2 -> throw new SecondException();
            case 3 -> throw new ThirdException();
            default -> System.out.println("No custom exception triggered.");
        }
    }

    public static void task6(Scanner scanner) {
        try {
            int code = scanner.nextInt();
            triggerCustomException(code);
        } catch (FirstException | SecondException | ThirdException e) {
            System.out.println("Caught custom exception: " + e.getClass().getSimpleName());
        }
    }

    // 7. Age validation (0 to 120 inclusive)
    public static void task7(Scanner scanner) {
        try {
            int age = scanner.nextInt();
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age out of range");
            }
            System.out.println("Age: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Age must be between 0 and 120.");
        }
    }

    // 8. Basic email check
    public static void task8(Scanner scanner) {
        try {
            String email = scanner.next().trim();
            int atIndex = email.indexOf('@');
            int dotAfterAt = atIndex >= 0 ? email.indexOf('.', atIndex) : -1;

            if (atIndex <= 0 || dotAfterAt <= atIndex + 1 || dotAfterAt == email.length() - 1) {
                throw new IllegalArgumentException("Malformed email");
            }
            System.out.println("Valid email address.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid email address.");
        }
    }

    // 9. Integer quotient; throws if second integer <= 0
    public static void task9(Scanner scanner) {
        try {
            int dividend = scanner.nextInt();
            int divisor = scanner.nextInt();

            if (divisor <= 0) {
                throw new ArithmeticException("Divisor must be positive");
            }
            System.out.println("Quotient: " + (dividend / divisor));
        } catch (ArithmeticException e) {
            System.out.println("Error: Second integer must be greater than 0.");
        }
    }

    // 10. Count words in a file
    public static void task10(Scanner scanner) {
        String fileName = scanner.next();
        int words = 0;

        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            while (fileScanner.hasNext()) {
                fileScanner.next();
                words++;
            }
            System.out.println("Total words: " + words);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found -> " + fileName);
        }
    }

    // 11. Uppercase, reverse, and vowel count on a string
    public static void task11(Scanner scanner) {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        String input = scanner.hasNextLine() ? scanner.nextLine() : null;

        try {
            if (input == null) {
                throw new NullPointerException("Input is null");
            }
            if (input.isBlank()) {
                throw new IllegalArgumentException("Input is empty or blank");
            }

            System.out.println("Uppercase: " + input.toUpperCase());
            System.out.println("Reversed: " + new StringBuilder(input).reverse());

            int vowels = 0;
            String lower = input.toLowerCase();
            for (int i = 0; i < lower.length(); i++) {
                char ch = lower.charAt(i);
                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                }
            }
            System.out.println("Vowels count: " + vowels);
        } catch (NullPointerException e) {
            System.out.println("Error: String cannot be null.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: String cannot be empty.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            task1(scanner);
            task2(scanner);
            task3(scanner);
            task4(scanner);
            task5(scanner);
            task6(scanner);
            task7(scanner);
            task8(scanner);
            task9(scanner);
            task10(scanner);
            task11(scanner);
        }
    }
}
