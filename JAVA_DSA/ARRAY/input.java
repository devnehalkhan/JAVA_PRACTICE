
package JAVA_DSA.ARRAY;
import java.util.*;

public class input {
    public static void main(String args[]){
        System.out.println("Enter the Size of array -");
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int numbers[]=new int[size];
        //INPUT
        for(int i=0;i<size;i++){
            numbers[i]=sc.nextInt();

        }

        //Output
        for(int i=0;i<size;i++){
            System.out.print(numbers[i]+" ");

        }
        sc.close();


    }

    
}
