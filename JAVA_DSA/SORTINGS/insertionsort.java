
package JAVA_DSA.SORTINGS;

public class insertionsort {

    public static void isort(int arr[]) {

        for(int i = 1; i < arr.length; i++) {

            int current = arr[i];

            int j = i - 1;

            while(j >= 0 && arr[j] > current) {

                arr[j + 1] = arr[j];

                j--;
            }

            arr[j + 1] = current;
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String args[]) {

        int arr[] = {7, 4, 5, 2, 9};

        isort(arr);
    }
}
