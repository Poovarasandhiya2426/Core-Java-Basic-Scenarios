package exception;

import java.util.Scanner;

public class FinallyExecution {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers :");

        int a= sc.nextInt();

        int b= sc.nextInt();



        try {
            int c =a/b;

            System.out.println(c);
        }
        catch (ArithmeticException ae) {
            System.out.println("Error Message : "+ae.getMessage());
        }
        finally {
            System.out.println("Exception handle or not finally block will be executed");
        }
    }
}
