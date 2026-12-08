import java.util.Scanner;

public class Q13_CountGreaterThanNumber {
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
            if (a[i] > target) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) for the input array
