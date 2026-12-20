
import java.util.*;

public class func3 {

    public static double resultAvg(int x, int y, int z) {
        double avg = (x + y + z) / 3.0;
        return avg;
    }

    public static void main(String args[]) {

        System.out.println("Enter the 3 numbers - ");

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double avg = resultAvg(a, b, c);

        System.out.println("Average = " + avg);

        sc.close();
    }
}
