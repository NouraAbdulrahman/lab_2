import java.util.Scanner;
import java.util.Random;
import java.util.Collections;
import java.util.Arrays;


public class lab_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the minimum value of the range: ");
        int min = input.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int max = input.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int count = input.nextInt();

        randomNumber(min, max, count);
        System.out.println();

        String password = "3456";
        int total = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
        if (total >= 8)
            System.out.println("Password is strong");
        else if (total >= 5)
            System.out.println("Password is moderately strong");
        else
            System.out.println("Password is weak");
        fibonacci(10);
        System.out.println();

        //Q1-----------------------------------------------------------
        String[] words = {"cat", "dog", "red", "is", "am"};
        int max1 = 0;

        for (String word : words) {
            if (word.length() > max1) {
                max1 = word.length();
            }
        }

        for (String word : words) {
            if (word.length() == max1) {
                System.out.print(word + ",");
            }
        }

        //Q2------------------------------------------------------------------
        System.out.println();
        int[] array = {1, 1, 1, 3, 3, 5};

        int count3 = 0;
        int count1 = 0;
        int count9 = 0;

        for (int num : array) {

            if (num == 3) {
                count3++;
            }

            if (num == 1) {
                count1++;
            }

            if (num == 9) {
                count9++;
            }
        }

        System.out.println("3 occurs " + count3 + " times");
        System.out.println("1 occurs " + count1 + " times");
        System.out.println("9 occurs " + count9 + " time");

        //Q3--------------------------------------------------------------------
        Integer[] arr = {1, 4, 17, 7, 25, 3, 100};
        int k = 3;

        Arrays.sort(arr, Collections.reverseOrder());

        System.out.print("3 largest elements of the said array are:");

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }


        //Q4---------------------------------------------------------------------
        System.out.println();
        int[] array2 = {5, 4, 3, 2, 1};

        for (int i = 0; i < array2.length / 2; i++) {

            int temp = array2[i];
            array2[i] = array2[array2.length - 1 - i];
            array2[array2.length - 1 - i] = temp;
        }

        for (int num : array2) {
            System.out.print(num + " ");
        }
        //Q5---------------------------------------------------------------

        System.out.print("Enter the size of the array: ");
        int n = input.nextInt();

        int[] arr1 = new int[n];
        int choice;

        do {
            System.out.println("\n1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search an element");
            System.out.println("4. Stop");
            System.out.println("5. Sort the array");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n; i++) {
                        arr1[i] = input.nextInt();
                    }
                    break;

                case 2:
                    System.out.println("Array elements are:");
                    for (int i = 0; i < n; i++) {
                        System.out.print(arr1[i] + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter element to search: ");
                    int key = input.nextInt();

                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (arr1[i] == key) {
                            System.out.println("Element found at position " + (i + 1));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Element not found");
                    }
                    break;

                case 4:
                    System.out.println("Program stopped");
                    break;

                case 5:
                    Arrays.sort(arr1);
                    System.out.println("Array sorted successfully");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        input.close();
    }

    //Q6-----------------------------------------------------------------
    public static void randomNumber(int min, int max, int count) {

        Random r = new Random();

        for (int i = 0; i < count; i++) {

            int num = r.nextInt(max - min + 1) + min;

            System.out.print(num + " ");
        }
    }

        //Q7---------------------------------------------------------------
        public static int checkLength (String password){

            if (password.length() >= 8)
                return 3;

            if (password.length() >= 6)
                return 2;

            return 0;
        }

        public static int checkSpecialCharacters (String password){

            if (password.contains("@") ||
                    password.contains("#") ||
                    password.contains("$") ||
                    password.contains("%"))
                return 2;

            return 0;
        }

        public static int checkUpperCaseLowerCase (String password){

            boolean upper = false;
            boolean lower = false;

            for (int i = 0; i < password.length(); i++) {

                char ch = password.charAt(i);

                if (ch >= 'A' && ch <= 'Z')
                    upper = true;

                if (ch >= 'a' && ch <= 'z')
                    lower = true;
            }

            if (upper && lower)
                return 3;

            return 0;
        }


//Q8----------------------------------------------------------------

        public static void fibonacci ( int terms){

            int first = 0;
            int second = 1;

            for (int i = 1; i <= terms; i++) {

                System.out.print(first + " ");

                int next = first + second;
                first = second;
                second = next;
            }
        }
    }

