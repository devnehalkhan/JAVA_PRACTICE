package JAVA_DSA.ARRAY;

public class CheckSorted {
    public static boolean isSorted(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;

    }

    public static void main(String args[]) {
        int arr1[] = { 3, 456, 67 };
        int arr2[] = { 3, 45, 23 };
        System.out.println(isSorted(arr1));
        System.out.println(isSorted(arr2));

    }

}
