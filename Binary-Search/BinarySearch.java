import java.util.*;

class BinarySearch {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Sorted array
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 14};

        System.out.print("Enter the key element: ");
        int key = sc.nextInt();

        System.out.println("Array: " + Arrays.toString(a));

        int result = binarySearch(a, key);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }

    public static int binarySearch(int[] a, int key) {
        int left = 0;
        int right = a.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (a[mid] == key) {
                return mid; // element found
            } else if (a[mid] < key) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }
        return -1; // element not found
    }
}