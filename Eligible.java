import java.util.*;

public class Eligible {

    //  Vote Eligible or Not
    public static boolean isEligible(int age) {
        if (age > 18) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age :");
        int age = sc.nextInt();
        System.out.println("Eligible to Vote? " + isEligible(age));
    }
}