package Arrays;
import java.util.Scanner;
public class IsPrime {
    static void isPrime(int n){
        if(n<2){
            System.out.println("Not Prime");
            return;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                System.out.println("Not Prime");
                return;
            }
        }
        System.out.println("Prime");
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        isPrime(n);
    }
}
