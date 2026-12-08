import java.util.Scanner;

public class Q29_PrintNToOneRecursion {
    static void printNumbers(int n) {
        if (n < 1) {
            return;
        }
        System.out.print(n + " ");
        printNumbers(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printNumbers(n);
    }
}
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n) due to recursion call stack
