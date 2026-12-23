package JAVA_DSA.RECURSIONS;

public class reverseString {

    public static String reverse(String str, int size) {

        // Base case
        if (size == 0) {
            return "";
        }

        // Recursive call
        return str.charAt(size - 1) + reverse(str, size - 1);
    }

    public static void main(String args[]) {

        String str = "hello";
        int size = str.length();

        System.out.println(reverse(str, size));
    }
}