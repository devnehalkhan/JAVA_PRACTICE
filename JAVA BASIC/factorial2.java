
import java.util.*;

public class factorial2 {

    public static int factorial(int n) {


        if(n<0){
            System.out.println("Invalid Number");
            return -1 ;
        }
        int fact = 1;

        for (int i = n; i >= 1; i--) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String args[]) {

        System.out.print("Enter the number - ");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int result = factorial(n);

        System.out.println("Factorial is - " + result);

        sc.close();
    }
}
