package exceptions_homework;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Pattern;

class FirstException extends Exception {
    public FirstException(String message) {
        super(message);
    }
}

class SecondException extends Exception {
    public SecondException(String message) {
        super(message);
    }
}

class ThirdException extends Exception {
    public ThirdException(String message) {
        super(message);
    }
}

public class ExceptionsHomework {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        task1Reciprocal(scanner);
        task2ArraySum(scanner);
        task3Division(scanner);
        task4ReadFile(scanner);
        task5SquareRoot(scanner);
        task6ThreeExceptions();
        task7AgeValidation(scanner);
        task8EmailValidation(scanner);
        task9Quotient(scanner);
        task10WordCount(scanner);
        task11StringOperations(scanner);

        scanner.close();
    }

    // 1. Reciprocal of an integer
    static void task1Reciprocal(Scanner scanner) {
        System.out.print("1. Enter an integer for reciprocal: ");
        try {
            int n = Integer.parseInt(scanner.nextLine().trim());
            if (n == 0) {
                throw new ArithmeticException("Cannot compute reciprocal of 0.");
            }
            System.out.println("   Reciprocal: " + (1.0 / n));
        } catch (NumberFormatException e) {
            System.out.println("   Error: Please enter a valid integer.");
        } catch (ArithmeticException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 2. Sum of an integer array
    static void task2ArraySum(Scanner scanner) {
        System.out.print("2. Enter array size: ");
        try {
            int size = Integer.parseInt(scanner.nextLine().trim());
            if (size < 0) {
                throw new IllegalArgumentException("Array size cannot be negative.");
            }
            int[] arr = new int[size];
            int sum = 0;
            for (int i = 0; i < size; i++) {
                System.out.print("   Element " + i + ": ");
                arr[i] = Integer.parseInt(scanner.nextLine().trim());
                sum += arr[i];
            }
            System.out.println("   Sum: " + sum);
        } catch (NumberFormatException e) {
            System.out.println("   Error: Non-integer value entered.");
        } catch (IllegalArgumentException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 3. Divide two numbers
    static void task3Division(Scanner scanner) {
        try {
            System.out.print("3. Enter first number: ");
            double a = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("   Enter second number: ");
            double b = Double.parseDouble(scanner.nextLine().trim());
            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed.");
            }
            System.out.println("   Result: " + (a / b));
        } catch (NumberFormatException e) {
            System.out.println("   Error: Invalid number format.");
        } catch (ArithmeticException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 4. Read and print file contents
    static void task4ReadFile(Scanner scanner) {
        System.out.print("4. Enter file path to read: ");
        String path = scanner.nextLine().trim();
        File file = new File(path);
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                System.out.println("   " + fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("   Error: File not found or cannot be opened: " + path);
        }
    }

    // 5. Square root with try-catch-finally
    static void task5SquareRoot(Scanner scanner) {
        System.out.print("5. Enter an integer for square root: ");
        try {
            int n = Integer.parseInt(scanner.nextLine().trim());
            if (n < 0) {
                throw new IllegalArgumentException("Negative number");
            }
            System.out.println("   Square root: " + Math.sqrt(n));
        } catch (IllegalArgumentException e) {
            System.out.println("   Invalid number");
        } finally {
            System.out.println("   Good bye");
        }
    }

    // 6. Throw three custom exceptions and catch them in one clause
    static void throwAllThree(int choice) throws FirstException, SecondException, ThirdException {
        if (choice == 1) {
            throw new FirstException("First custom exception");
        } else if (choice == 2) {
            throw new SecondException("Second custom exception");
        } else {
            throw new ThirdException("Third custom exception");
        }
    }

    static void task6ThreeExceptions() {
        System.out.println("6. Catching three custom exceptions:");
        for (int i = 1; i <= 3; i++) {
            try {
                throwAllThree(i);
            } catch (FirstException | SecondException | ThirdException e) {
                System.out.println("   Caught: " + e.getMessage());
            }
        }
    }

    // 7. Age validation (0..120)
    static void task7AgeValidation(Scanner scanner) {
        System.out.print("7. Enter your age: ");
        try {
            int age = Integer.parseInt(scanner.nextLine().trim());
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }
            System.out.println("   Valid age: " + age);
        } catch (NumberFormatException e) {
            System.out.println("   Error: Please enter a valid integer.");
        } catch (IllegalArgumentException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 8. Email validation
    static void task8EmailValidation(Scanner scanner) {
        System.out.print("8. Enter an email address: ");
        try {
            String email = scanner.nextLine().trim();
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException("Invalid email address: " + email);
            }
            System.out.println("   Valid email: " + email);
        } catch (IllegalArgumentException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 9. Quotient of two integers (second must be > 0)
    static void task9Quotient(Scanner scanner) {
        try {
            System.out.print("9. Enter first integer: ");
            int a = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("   Enter second integer (> 0): ");
            int b = Integer.parseInt(scanner.nextLine().trim());
            if (b <= 0) {
                throw new IllegalArgumentException("Second integer must be greater than 0.");
            }
            System.out.println("   Quotient: " + (a / b));
        } catch (NumberFormatException e) {
            System.out.println("   Error: Please enter valid integers.");
        } catch (IllegalArgumentException e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    // 10. Count words in a file
    static void task10WordCount(Scanner scanner) {
        System.out.print("10. Enter file path to count words: ");
        String path = scanner.nextLine().trim();
        File file = new File(path);
        try (Scanner fileScanner = new Scanner(file)) {
            int count = 0;
            while (fileScanner.hasNext()) {
                fileScanner.next();
                count++;
            }
            System.out.println("    Word count: " + count);
        } catch (FileNotFoundException e) {
            System.out.println("    Error: File not found or cannot be opened: " + path);
        }
    }

    // 11. String operations with validation
    static void task11StringOperations(Scanner scanner) {
        System.out.print("11. Enter a string: ");
        try {
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                throw new IllegalArgumentException("Input string cannot be null or empty.");
            }
            String upper = input.toUpperCase();
            String reversed = new StringBuilder(input).reverse().toString();
            int vowels = 0;
            for (char c : input.toLowerCase().toCharArray()) {
                if ("aeiou".indexOf(c) != -1) {
                    vowels++;
                }
            }
            System.out.println("    Uppercase: " + upper);
            System.out.println("    Reversed:  " + reversed);
            System.out.println("    Vowels:    " + vowels);
        } catch (IllegalArgumentException | InputMismatchException e) {
            System.out.println("    Error: " + e.getMessage());
        }
    }
}
