package mini_projects;

import java.util.Scanner;

public class CalculatorApplication {

    static void main() {

        Scanner sc= new Scanner(System.in);

        Calculator objCal= new Calculator();

        System.out.println("Enter the first number = ");
        objCal.a=sc.nextDouble();

        System.out.println("Enter the second number = ");
        objCal.b=sc.nextDouble();

        //Display screen(Operators)

        System.out.println("\nChoose Operation:");

        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        //choice
        System.out.println("Enter ur choice");
        objCal.choice= sc.nextInt();

        //check user choice
        if(objCal.choice==1) {
            objCal.addition();
        } else if (objCal.choice==2) {
            objCal.subtraction();

        } else if (objCal.choice==3) {
            objCal.multiplication();
        } else if (objCal.choice==4) {
            objCal.division();
        }
        else {
            System.out.println(("invalid choice"));
        }
        sc.close();

    }
}

class Calculator {

    double a;
    double b;

    double result;

    int choice;

    public void addition() {

         result = a+b;
         System.out.println(("addition = "+result ));

    }

    public void subtraction() {

        result = a-b;
        System.out.println(("subtraction = "+result ));
    }

    public void multiplication() {
        result = a*b;
        System.out.println(("multiplication = "+result ));

    }

    public void division() {

        if(b==0) {
            System.out.println(("cant divided by zero"));
        }
        else {
            result = a / b;
            System.out.println(("division = " + result));
        }

    }

}