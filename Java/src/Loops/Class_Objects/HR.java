/* Salary Increment for Employees

Create two classes:

Employee
- Create a return method calculateIncrement(double salary, int experience).
- Experience greater than or equal to 5: 20% increment.
- Experience greater than or equal to 3: 10% increment.
- Otherwise: 5% increment.
- Return increment amount.
HR
- Use a for loop to process 5 employees.
- Pass salary and experience.
- Store the returned increment and display it. */


package Loops.Class_Objects;

public class HR {

    static void main() {

        Employee objEmp= new Employee();


        for (int i=1; i<=5;i++) {

            double salary = 0;
            int experience = 0;

            if(i==1) {
                salary=65000;
                experience=7;
            }
            else if(i==2) {
                salary = 55000;
                experience = 4;
            } else if (i==3) {
                salary=42000;
                experience=4;

            } else if (i==4) {
                salary=25000;
                experience=2;

            } else  {

                salary=75000;
                experience=6;

            }

            double increment=objEmp.calculateIncrement(salary,experience);
            System.out.println("Employee ID: " + i);
            System.out.println("Salary: " + salary);
            System.out.println("Experience: " + experience);
            System.out.println("Increment: " + increment);
            System.out.println("----------------------");

        }

        }

    }


class Employee {

   public double  calculateIncrement(double salary, int experience) {

       if(experience>=5 ) {
          return   salary=salary *20/100;

       }
       else if (experience>=3) {
           return  salary=salary*10/100;
           
       }
       else {
           return salary=salary*5/100;
       }

   }
}

