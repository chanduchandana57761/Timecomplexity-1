import java.util.Scanner;

public class Q06_PrintEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 2; i <= n; i += 2) {
            System.out.print(i + " ");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)
