import java.util.Scanner;

public class Q12_AverageOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        if (n > 0) {
            System.out.println("Average: " + (double) sum / n);
        } else {
            System.out.println("Array is empty");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) for the input array
