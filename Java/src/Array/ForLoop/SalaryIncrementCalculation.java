/*
20. Salary Increment Calculation
- Store 5 employee salaries in an array.
- Give each employee a 10% increment.
- Print old salary and new salary.
 */
package Array.ForLoop;

import java.util.Scanner;

public class SalaryIncrementCalculation {

    static void main() {

        Scanner sc = new Scanner(System.in);

        double[] salary = new double[5];

        double increment=0;
        double oldsalary=0;
        double newSalary=0;

        System.out.println("Enter the Employee salary : ") ;

        for(int i=0; i<salary.length; i++) {

            System.out.println("Enter the Employee : " +(i+1)+  " salary = ") ;
            salary[i]=sc.nextDouble();
            oldsalary=salary[i];
            increment= (oldsalary * 10)/100;
            newSalary=oldsalary+increment;

            System.out.println("Old Salary = "+ oldsalary + " | 10% increment  new salary= " + newSalary);

        }

sc.close();


    }

}
