import java.util.*;

public class func5 {
    public static void greaterNum(int x, int y) {
        if (x > y) {
            System.out.println(x);
        } else {
            System.out.println(y);
            ;
        }

    }

    public static void main(String args[]) {
        System.out.println("Enter two numbers -");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print(" The greates number is - ");
        greaterNum(a, b);
        sc.close();

    }

}
