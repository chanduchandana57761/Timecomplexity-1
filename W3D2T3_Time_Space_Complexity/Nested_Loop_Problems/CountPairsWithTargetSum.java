import java.util.Scanner;

public class Q18_CountPairsWithTargetSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == target) {
                    count++;
                }
            }
        }

        System.out.println("Number of pairs: " + count);
    }
}
// Time Complexity: O(n^2)
// Auxiliary Space Complexity: O(n) for the input array
