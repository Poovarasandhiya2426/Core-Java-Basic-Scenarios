/*
2. Employee Salaries
- Create an array to store 5 employee salaries.
- Print each employee's salary.
 */

package Array.basics;

public class EmployeeSalaries {

    static void main() {

        double[] salary={ 40000,20000,34000,55000,34000} ;

        for (int i=0 ;i<salary.length; i++) {
            System.out.println("Employee ID  "+ (i+1) + " = "+salary[i]);
        }

    }
}
