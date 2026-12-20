
import java.util.*;

public class func4 {

    public static int oddSum(int n) {
        int sum = 0;

        for (int i = n; i >= 1; i--) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }

        return sum;
    }
    public static void main(String args[]) {
        System.out.println("Enter the number - ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int sum = oddSum(n);

        System.out.println("Sum of odd numbers = " + sum);

        sc.close();
    }
}
