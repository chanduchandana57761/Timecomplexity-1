import java.util.Scanner;

public class Q26_CreateArrayOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) for the created array
