
package JAVA_DSA.ARRAY;

public class highestOccur {

    public static void oCount(int arr[]) {

        int maxCount = 0;
        int maxElement = 0;

        for (int i = 0; i < arr.length-1; i++) {

            int count = 0;

            for (int j = 0; j < arr.length-1; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxElement = arr[i];
            }
        }

        System.out.println("Highest Occurring Element: " + maxElement);
        System.out.println("Maximum Times Occurred: " + maxCount);
    }

    public static void main(String args[]) {

        int arr[] = {2, 3, 5, 2, 3,3,3,3, 6,2, 8, 4};

        oCount(arr);
    }
}
