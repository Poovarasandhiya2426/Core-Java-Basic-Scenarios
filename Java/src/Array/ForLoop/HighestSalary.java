/*13. Highest Salary
- Store 5 employee salaries.
        - Find the highest salary using a for loop.

 */
package Array.ForLoop;

import java.util.Scanner;

public class HighestSalary {
    static void main() {

        Scanner sc= new Scanner(System.in);

        double[] salary= new double[5];

        double highestSalary=salary[0];

        System.out.println("Enter the 5 employee salary : ");

        for(int i=0; i<salary.length; i++) {

            System.out.println("Enter Employee "+(i+1) +" Salary : ");
            salary[i]=sc.nextDouble();

            if(salary[i]>highestSalary) {
                highestSalary = salary[i];

            }
        }


        System.out.println("highestSalary : " +highestSalary);

        sc.close();

    }
}
