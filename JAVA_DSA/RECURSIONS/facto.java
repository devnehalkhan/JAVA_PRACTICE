
package JAVA_DSA.RECURSIONS;

public class facto {

    static int ans = 1;

    public static void fact(int n) {

        if (n == 1 || n == 0) {
            System.out.println(ans);
            return;
        }

        ans = ans * n;

        fact(n - 1);
    }

    public static void main(String[] args) {

        int m = 5;

        fact(m);
    }
}
