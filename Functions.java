import java.util.*;

public class Functions {

    // 1. Sum
    public static int calculateSum(int a, int b) {
        return a + b;
    }

    // 2. Product
    public static int calculateProduct(int a, int b) {
        return a * b;
    }

    // 3. Multiply
    public static int multiply(int a, int b) {
        return a * b;
    }

    // 4. Factorial
    public static void printFactorial(int n) {
        if (n < 0) {
            System.out.println("Invalid Number");
            return;
        }
        int factorial = 1;
        for (int i = n; i >= 1; i--) {
            factorial = factorial * i;
        }
        System.out.println(factorial);
    }

    // 5. Prime or Not?
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 6. Even or Not?
    public static boolean isEven(int n) {
        if (n % 2 == 0) return true;
        else return false;
    }

    // 7. Table Print
    public static void printTable(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum = " + calculateSum(a, b));
        System.out.println("Product = " + calculateProduct(a, b));
        System.out.println("Multiply = " + multiply(a, b));

        System.out.println("Factorial of a = ");
        printFactorial(a);

        System.out.println("Is Prime? " + isPrime(a));
        System.out.println("Is Even? " + isEven(a));

        System.out.println("Table of a = ");
        printTable(a);
    }
}