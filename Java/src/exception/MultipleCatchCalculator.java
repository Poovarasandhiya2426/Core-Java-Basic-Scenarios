package exception;

import java.util.Scanner;

public class MultipleCatchCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] num = {10, 20, 30, 40};

        System.out.println("Enter two numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Enter num index (0-3):");

        int index = sc.nextInt();

        try {

            // Division
            int c = a / b;

            System.out.println("Division Result: " + c);

            // Array Access
            System.out.println("Enter Number " + num[index]);

            System.out.println("Addition Result: " + (a + num[index]));

        }
        catch (ArithmeticException ae) {

            System.out.println("Arithmetic Error: " + ae.getMessage());

        }
        catch (ArrayIndexOutOfBoundsException ai) {

            System.out.println("Array Error: " + ai.getMessage());

        }
        finally {
            System.out.println("Calculator Execution Completed");
        }

        sc.close();
    }
}