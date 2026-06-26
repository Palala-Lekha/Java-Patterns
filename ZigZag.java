
import java.util.Scanner;

public class ZigZag {
    public static void main(String[] args) {
        // write your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = sc.nextInt();
        char symb = sc.next().charAt(0);
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    if (j == k) {
                        System.out.print(symb);
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    if (j + k == n - 1) {
                        System.out.print(symb);
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
        
    }
}