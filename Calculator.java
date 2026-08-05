package Arrays;
import java.util.Scanner;
public class Calculator {
    public static int add(int a,int b) {
        return a + b;
    }
    public static int sub(int a,int b){
        return a-b;
    }
    public static int mul(int a,int b){
        return a*b;
    }
    public static int div(int a,int b){
        return a/b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int a=sc.nextInt();

        System.out.println("Enter second number:");
        int b=sc.nextInt();

        System.out.println("Enter operator(+,-,*,/):");
        char op=sc.next().charAt(0);

        if (op == '+') {
            System.out.println("Result="+add(a,b));
        }
        else if(op=='-'){
            System.out.println("Result="+sub(a,b));
        }
        else if(op=='*'){
            System.out.println("Result="+mul(a,b));
        }
        else if(op=='/') {
            if (b == 0) {
                System.out.println("Division is not possible.");
            } else {
                System.out.println("Result=" + div(a, b));
            }
        }
        else{
            System.out.println("Invalid operator");
        }

sc.close();
    }

}
