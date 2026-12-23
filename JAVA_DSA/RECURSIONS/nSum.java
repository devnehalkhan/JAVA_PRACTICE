
package JAVA_DSA.RECURSIONS;

public class nSum {

    public static int sumN(int n) {

         if(n==1){
            return 1;

         }
         int ans=sumN(n-1);
         return ans+n;
    }

    public static void main(String args[]) {

        int n = 5;

        System.out.println(sumN(n));
    }
}
