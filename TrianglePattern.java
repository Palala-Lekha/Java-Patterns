
import java.util.Scanner;

public class TrianglePattern {
    public static void main(String[] args) {
        // write your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int alphabet = 65;
            for (int j = n - 1; j > i; j--) {
                System.out.print(" ");
            }
            for (int k = 0; k <= i; k++) {
                System.out.print((char)(alphabet + k) + " ");
            }
            System.out.println();
        }
     }
}