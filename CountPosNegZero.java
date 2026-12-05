import java.util.*;

public class CountPosNegZero {

    //  Count Positive, Negative, Zero
    public static void countNumbers() {
        Scanner sc = new Scanner(System.in);
        int pos = 0, neg = 0, zero = 0;
        int choice;

        do {
            System.out.println("Enter a number:");
            int num = sc.nextInt();

            if (num > 0) {
                pos++;
            } else if (num < 0) {
                neg++;
            } else {
                zero++;
            }

            System.out.println("Continue? 1 for Yes, 0 for No:");
            choice = sc.nextInt();

        } while (choice == 1);

        System.out.println("Positive = " + pos);
        System.out.println("Negative = " + neg);
        System.out.println("Zero = " + zero);
    }

    public static void main(String[] args) {
        countNumbers();
    }
}