import java.util.*;

public class func6 {
    public static void funcExponent(int x, int y) {
        int result = 1;
        for (int i = 1; i <= y; i++) {
            result = result * x;

        }
        System.out.print(result);

    }

    public static void main(String args[]) {
        System.out.println(" Enter the numbers -");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        funcExponent(a, b);
        sc.close();

    }

}
