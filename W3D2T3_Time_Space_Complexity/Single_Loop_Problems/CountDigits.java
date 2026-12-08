import java.util.Scanner;

public class Q07_CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        if (n == 0) {
            count = 1;
        } else {
            while (n != 0) {
                count++;
                n = n / 10;
            }
        }

        System.out.println("Number of digits: " + count);
    }
}
// Time Complexity: O(log10 |n|)
// Auxiliary Space Complexity: O(1)
