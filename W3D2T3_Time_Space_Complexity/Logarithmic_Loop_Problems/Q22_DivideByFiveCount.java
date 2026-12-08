import java.util.Scanner;

public class Q22_DivideByFiveCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int count = 0;

        while (n > 0) {
            n = n / 5;
            count++;
        }

        System.out.println("Number of divisions: " + count);
    }
}
// Time Complexity: O(log5 n)
// Auxiliary Space Complexity: O(1)
