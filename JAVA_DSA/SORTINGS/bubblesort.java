
package JAVA_DSA.SORTINGS;

public class bubblesort {

    public static void bsort(int arr[]) {

        for(int i=0; i<arr.length-1; i++) {

            for(int j=0; j<arr.length-i-1; j++) {

                if(arr[j] > arr[j+1]) {

                    int swap = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = swap;

                }
            }
        }

        for(int i=0; i<arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String args[]) {

        int arr[] = {2,21,31,1,6,1,45,90};

        bsort(arr);
    }
}
