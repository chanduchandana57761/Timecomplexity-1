import java.util.Scanner;

public class Q19_Repeated123Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 3; j++) {
                System.out.print(((j - 1) % 3 + 1) + " ");
            }
            System.out.println();
        }
    }
}
// Assumption: print N rows; each row repeats 1 2 3 exactly N times.
// Time Complexity: O(n^2)
// Auxiliary Space Complexity: O(1)
