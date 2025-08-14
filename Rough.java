import java.util.*;

public class Rough {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.println("The number is not prime");
                break;
            } else {
                System.out.println("The number is Prime");
            }
        }
        sc.close();
    }
}
