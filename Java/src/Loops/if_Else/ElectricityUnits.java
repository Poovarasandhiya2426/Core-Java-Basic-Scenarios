/*
Electricity Units
- Calculate electricity bills for 5 customers.
- Use a for loop.
- For each customer:
  - Units up to 100: ₹2/unit.
  - Units 101–200: ₹3/unit.
  - Above 200: ₹5/unit.
- Display each customer's bill.
 */

package Loops.if_Else;

public class ElectricityUnits {

    static void main() {

        for(int i=1; i<=5;i++) {

            int unit = 0;
            int bill = 0;

            if (i == 1) {
                unit = 80;
            }
            else if (i == 2) {
                unit = 100;
            }
            else if (i == 3) {
                unit = 150;
            }
            else if (i == 4) {
                unit = 200;
            }
            else {
                unit = 250;
            }

            if (unit <= 100) {
                bill = unit * 2;
            }
            else if (unit <= 200) {
                bill = unit * 3;
            }
            else {
                bill = unit * 5;
            }

            System.out.println("Customer ID: " + i);
            System.out.println("Units: " + unit);
            System.out.println("Electricity Bill: " + bill);
            System.out.println("----------------------");
        }
    }
}