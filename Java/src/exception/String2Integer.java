package exception;

import java.util.Scanner;

public class String2Integer {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Name.........");


        String name=sc.nextLine();

        System.out.println("Enter the Age.........");
        String age=sc.nextLine();


        try {

            int CustomerAge= Integer.parseInt(age);
            System.out.println("Customer Name: " +name);
            System.out.println("Age : "+CustomerAge);
        }
        catch (NumberFormatException ne) {
            System.out.println("Please enter age in numbers only");
            System.out.println("Error Message :" + ne.getMessage());
        }
    }
}
