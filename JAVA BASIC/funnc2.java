import java.util.*;
public class funnc2 {
    public static int addNum(int a,int b){
         
        return a+b;
    }
    public static void main(String args[]){
        System.out.println("Enter the nmber - ");
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=addNum(a, b);
        System.out.println(sum);
    
        sc.close();





    }
}
