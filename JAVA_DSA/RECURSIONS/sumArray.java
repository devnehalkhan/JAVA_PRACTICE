package JAVA_DSA.RECURSIONS;

public class sumArray {

    public static int sumArr(int arr[], int size) {

        
        if (size == 0) {
            return 0;
        }

        
        return arr[size - 1] + sumArr(arr, size - 1);
    }

    public static void main(String args[]) {

        int arr[] = {2, 4, 2, 5};
        int size = 4;

        System.out.println(sumArr(arr, size));
    }
}