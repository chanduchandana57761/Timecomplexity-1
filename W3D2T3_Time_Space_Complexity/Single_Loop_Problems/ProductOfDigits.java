import java.util.Scanner;

public class Q08_ProductOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int product = 1;

        if (n == 0) {
            product = 0;
        } else {
            while (n > 0) {
                product *= n % 10;
                n = n / 10;
            }
        }

        System.out.println("Product of digits: " + product);
    }
}
// Time Complexity: O(log10 |n|)
// Auxiliary Space Complexity: O(1)
