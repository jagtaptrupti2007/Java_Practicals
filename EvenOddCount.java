import java.util.Scanner;
public class EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");

        // Accept array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int evenCount = 0;
        int oddCount = 0;
        System.out.println("\nEven numbers:");

        // Display even numbers
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
                evenCount++;
            }
        }
        System.out.println("\n\nOdd numbers:");

        // Display odd numbers
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
                oddCount++;
            }
        }

        // Display counts
        System.out.println("\n\nTotal even numbers = " + evenCount);
        System.out.println("Total odd numbers = " + oddCount);
        sc.close();
    }
}

