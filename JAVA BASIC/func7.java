
import java.util.*;

public class func7 {

    public static void fibo(int x) {

        int a = 0;
        int b = 1;

        for (int i = 1; i <= x; i++) {

            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }

    public static void main(String args[]) {

        System.out.println("Enter the number n-");

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        fibo(a);

        sc.close();
    }
}

