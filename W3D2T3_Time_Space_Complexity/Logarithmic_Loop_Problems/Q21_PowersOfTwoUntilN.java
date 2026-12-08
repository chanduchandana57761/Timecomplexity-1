import java.util.Scanner;

public class Q21_PowersOfTwoUntilN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long value = 1;

        while (value <= n) {
            System.out.print(value + " ");
            value *= 2;
        }
    }
}
// Time Complexity: O(log n)
// Auxiliary Space Complexity: O(1)
