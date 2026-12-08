import java.util.Scanner;

public class Q09_LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int largest = 0;

        while (n > 0) {
            int digit = n % 10;
            if (digit > largest) {
                largest = digit;
            }
            n = n / 10;
        }

        System.out.println("Largest digit: " + largest);
    }
}
// Time Complexity: O(log10 |n|)
// Auxiliary Space Complexity: O(1)
