import java.util.Scanner;

public class Q25_LargestPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("No positive power of 2");
            return;
        }

        long power = 1;
        while (power <= n / 2) {
            power *= 2;
        }

        System.out.println("Largest power of 2: " + power);
    }
}
// Time Complexity: O(log n)
// Auxiliary Space Complexity: O(1)
