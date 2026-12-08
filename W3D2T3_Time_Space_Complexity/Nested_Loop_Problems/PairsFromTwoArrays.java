import java.util.Scanner;

public class Q16_PairsFromTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println("(" + a[i] + ", " + b[j] + ")");
            }
        }
    }
}
// Time Complexity: O(n * m)
// Auxiliary Space Complexity: O(n + m) for the two input arrays
