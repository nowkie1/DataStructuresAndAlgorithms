
public class Recursion {

    // Factorial
    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // Fibonacci
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Recursive Binary Search
    public static int binarySearch(int[] arr, int target,
                                   int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (target < arr[mid]) {
            return binarySearch(arr, target, left, mid - 1);
        }

        return binarySearch(arr, target, mid + 1, right);
    }

    public static void demo() {
        System.out.println("\n--- Recursion ---");

        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Fibonacci of 7: " + fibonacci(7));

        int[] arr = {10, 20, 30, 40, 50};
        int index = binarySearch(arr, 40, 0, arr.length - 1);

        System.out.println("Binary search for 40: index " + index);
    }
}

