import java.util.*;

public class power.x^n.java {

    // 8. Power x^n
    public static int printPower(int x, int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x :");
        int x = sc.nextInt();
        System.out.println("Enter n :");
        int n = sc.nextInt();
        System.out.println(x + " ^ " + n + " = " + printPower(x, n));
    }
}