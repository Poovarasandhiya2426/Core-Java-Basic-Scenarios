/*
Scenario 2: ATM Menu System

Create a program using do-while loop.
- Display ATM menu.
- 1 – Check Balance
- 2 – Withdraw Money
- 3 – Exit
- Continue displaying the menu until the user selects 3.
 */

package Loops.while_loop;

import java.util.Scanner;

public class ATM_System {
    static void main() {

        Scanner sc = new Scanner(System.in);
        int a = 10;
        mass(a);

        System.err.println("aa"+a);

        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1 - Check Balance");
            System.out.println("2 - Withdraw Money");
            System.out.println("3 - Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();


            if (choice == 1) {
                System.out.println("Your Balance is Rs. 10,000");

            } else if (choice == 2) {
                System.out.println("Withdraw Money Selected");

            } else if (choice == 3) {

                System.out.println("Thank you! Visit Again.");

            } else {

                System.out.println("Invalid Choice. Try Again.");

            } }

            while (choice != 3) ;
                sc.close();
            }

          public static  void mass(int a){

                a = 20;


            }
        }



