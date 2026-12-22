
package JAVA_DSA.ARRAY;

public class secndHighOccur {

    public static void scndhighestOccur(int arr[]) {

        int maxcount = 0;
        int highestElement = 0;

        int maxcount2 = 0;
        int highestElement2 = -1;

        if (arr.length < 2) {
            System.out.println("No second highest frequency");
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            boolean visited = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    visited = true;
                    break;
                }
            }

            if (visited) {
                continue;
            }

            if (count > maxcount ||
                (count == maxcount && arr[i] < highestElement)) {

                maxcount2 = maxcount;
                highestElement2 = highestElement;

                maxcount = count;
                highestElement = arr[i];
            }

            else if (count > maxcount2 ||
                    (count == maxcount2 && arr[i] < highestElement2)) {

                maxcount2 = count;
                highestElement2 = arr[i];
            }
        }

        if (maxcount2 == 0) {
            System.out.println("No second highest frequency");
        } else {
            System.out.println("Second highest occurring element: " + highestElement2);
            System.out.println("Frequency: " + maxcount2);
        }
    }

    public static void main(String args[]) {

        int arr[] = {2, 3, 2, 4, 8, 5, 97, 45, 3, 3, 3};

        scndhighestOccur(arr);
    }
}
