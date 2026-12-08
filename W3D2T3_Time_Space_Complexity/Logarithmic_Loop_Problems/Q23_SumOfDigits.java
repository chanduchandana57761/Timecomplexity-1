import java.util.Scanner;

public class Q23_SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        System.out.println("Sum of digits: " + sum);
    }
}
// Time Complexity: O(log10 n), where n is the number's value
// Auxiliary Space Complexity: O(1)
