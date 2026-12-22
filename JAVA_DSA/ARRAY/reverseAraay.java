package JAVA_DSA.ARRAY;

public class reverseAraay {
    public static void reverse(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;

        }

    }

    public static void main(String args[]) {
        int arr1[] = { 23, 56, 34 ,67,54,100};
        reverse(arr1);

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

    }

}
