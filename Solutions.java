import java.util.*;

public class Solutions {

    // 1. Average
    public static int printAverage(int a, int b, int c) {
        return (a + b + c) / 3;
    }

    // 2. Sum Odd
    public static void printSumOdd(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }
        System.out.println("Sum of Odd = " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 numbers for Average:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Average = " + printAverage(a, b, c));

        System.out.println("Enter n for Sum of Odd:");
        int n = sc.nextInt();
        printSumOdd(n);
    }
}