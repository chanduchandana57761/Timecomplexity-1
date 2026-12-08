import java.util.Scanner;

public class Q27_CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] copy = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            copy[i] = a[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) for the original and copied arrays
