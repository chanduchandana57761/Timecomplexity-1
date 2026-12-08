import java.util.Scanner;

public class Q24_CheckPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Not a power of 2");
            return;
        }

        while (n % 2 == 0) {
            n = n / 2;
        }

        System.out.println(n == 1 ? "Power of 2" : "Not a power of 2");
    }
}
// Time Complexity: O(log n)
// Auxiliary Space Complexity: O(1)
