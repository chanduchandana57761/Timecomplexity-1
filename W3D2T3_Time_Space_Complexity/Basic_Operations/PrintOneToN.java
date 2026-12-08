import java.util.Scanner;

public class Q04_PrintOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)
