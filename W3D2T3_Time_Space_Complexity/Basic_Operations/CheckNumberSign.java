import java.util.Scanner;

public class Q03_CheckNumberSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n > 0) {
            System.out.println("Positive");
        } else if (n < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
}
// Time Complexity: O(1)
// Auxiliary Space Complexity: O(1)
