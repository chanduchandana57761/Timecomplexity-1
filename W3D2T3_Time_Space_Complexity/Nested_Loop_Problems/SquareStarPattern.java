import java.util.Scanner;

public class Q17_SquareStarPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
// Time Complexity: O(n^2)
// Auxiliary Space Complexity: O(1)
