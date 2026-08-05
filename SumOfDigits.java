package Arrays;
import java.util.Scanner;
public class SumOfDigits {
    static void SumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            int digits = n % 10;
            sum = sum + digits;
            n = n / 10;
        }
        System.out.println("Sum of digit=" + sum);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number:");
        int n = sc.nextInt();
        SumOfDigits(n);
    }
}
