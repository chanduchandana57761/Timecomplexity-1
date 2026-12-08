import java.util.Scanner;

public class Q20_PrintMatchingElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean found = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    System.out.println(a[i]);
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("No matching elements");
        }
    }
}
// Time Complexity: O(n^2)
// Auxiliary Space Complexity: O(n) for the input array
