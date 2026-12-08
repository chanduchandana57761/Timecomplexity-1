import java.util.Scanner;

public class Q15_AllElementsPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean allPositive = true;
        for (int i = 0; i < n; i++) {
            if (a[i] <= 0) {
                allPositive = false;
                break;
            }
        }

        System.out.println(allPositive ? "All elements are positive" : "Not all elements are positive");
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) for the input array
