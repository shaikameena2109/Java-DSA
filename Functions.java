import java.util.*;

public class Functions {

    // Q1. Calculate Sum of 2 numbers
    public static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    // Q2. Calculate Product of 2 numbers
    public static int calculateProduct(int a, int b) {
        return a * b;
    }

    // Q3. Multiply 2 numbers (same as Product)
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Q4. Factorial of a number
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum = " + calculateSum(a, b));
        System.out.println("Product = " + calculateProduct(a, b));
        System.out.println("Multiply = " + multiply(a, b));

        System.out.println("Factorial of a = ");
        printFactorial(a);
    }
}