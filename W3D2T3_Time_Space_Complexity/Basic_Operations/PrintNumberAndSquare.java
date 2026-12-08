import java.util.Scanner;

public class Q01_PrintNumberAndSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("Number: " + n);
        System.out.println("Square: " + (n * n));
    }
}
// Time Complexity: O(1)
// Auxiliary Space Complexity: O(1)
