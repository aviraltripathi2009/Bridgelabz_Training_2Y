package Arrays;

import java.util.Scanner;

public class Armstrong {
    static void armstrong(int n) {
        int a = n;
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum = sum + (digit * digit * digit);
            n = n / 10;
        }
        if (sum == a)
            System.out.println("Armstrong number:");
        else
            System.out.println("Not an Armstrong number");
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        armstrong(n);
    }
}
