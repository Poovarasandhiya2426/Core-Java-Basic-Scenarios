package exception;

import java.util.Scanner;

public class ArrayAccess {

    static void main() {

        Scanner sc = new Scanner(System.in);
        int[] empIDs={101,102,103,104,105};

        System.out.println("Enter employee index (0-4):");

        int index= sc.nextInt();

        try {
            System.out.println("Employee ID :" + empIDs[index]);
        } catch (ArrayIndexOutOfBoundsException ai) {
            System.out.println("Invalid index! Please enter index between 0 and 4.");
            System.out.println("Error Message : "+ai.getMessage());
        }
        sc.close();
    }
}
