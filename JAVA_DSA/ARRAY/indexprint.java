package JAVA_DSA.ARRAY;

import java.util.*;

public class indexprint {
    public static void main(String args[]) {
        System.out.println("Size of an array -");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }
        System.out.println(" Enter the  number you want to find its index -  ");

        int snum = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == snum) {

                System.out.println("The num found at index:" + i);
                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("Number is not present");
        }

        sc.close();
    }

}
