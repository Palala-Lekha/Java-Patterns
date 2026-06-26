
import java.util.Scanner;

public class Ladder {
    public static void main(String[] args) {
        // write your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("*    *");
            System.out.println("*    *");
            if (i != n -1) {
                System.out.println("******");
            }
        }
    }
}