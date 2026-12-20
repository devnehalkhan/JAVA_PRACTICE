import java.util.*;
public class functions{


    public static void printmyName(String name)
    {
        System.out.println(name);
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name - ");
        String name =sc.next();
        printmyName(name);
        sc.close();

    }
    
}