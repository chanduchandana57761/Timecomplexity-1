import java.util.Scanner;

public class Q05_SumOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum: " + sum);
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)
