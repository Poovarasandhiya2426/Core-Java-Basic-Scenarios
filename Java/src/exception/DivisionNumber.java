package exception;

import java.util.Scanner;

public class DivisionNumber {

    static void main() {

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter two numbers :");

        int a=sc.nextInt();
        int b=sc.nextInt();

        try {
            int c= a/b;
            System.out.println(c);
        }
        catch (ArithmeticException ae) {
            System.out.println("Division by zero is not possible");
        }
        sc.close();

    }
}
