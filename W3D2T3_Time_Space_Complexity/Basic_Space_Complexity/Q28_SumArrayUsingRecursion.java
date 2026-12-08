import java.util.Scanner;

public class Q28_SumArrayUsingRecursion {
    static int sumArray(int[] a, int index) {
        if (index == a.length) {
            return 0;
        }
        return a[index] + sumArray(a, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Sum: " + sumArray(a, 0));
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) due to recursion call stack (plus input array)
