import java.util.Scanner;

public class Q10_ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int value = Math.abs(n);
        int reverse = 0;

        while (value > 0) {
            reverse = reverse * 10 + value % 10;
            value = value / 10;
        }

        if (n < 0) {
            reverse = -reverse;
        }
        System.out.println("Reverse: " + reverse);
    }
}
// Time Complexity: O(log10 |n|)
// Auxiliary Space Complexity: O(1)
