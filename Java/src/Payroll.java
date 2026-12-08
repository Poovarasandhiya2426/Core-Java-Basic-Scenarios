public class Payroll {

    public static void main() {

        Employee objEmp= new Employee();
        Employee objEmp1= new Employee();

        objEmp.employeeID=10;
        objEmp.Employeename="Poovarasan";
       double a= objEmp.basicSalary=25000;
       int b= objEmp.bonusPercentage=20;
        objEmp.permanentEmployeeStatus=true;

        double totalSalary=(a*b/100)+a;

        System.out.println(totalSalary);

        objEmp1.employeeID=11;
        objEmp1.Employeename="Dhiya";
        double c= objEmp1.basicSalary=22000;
        int d= objEmp1.bonusPercentage=20;
        objEmp1.permanentEmployeeStatus=true;

        double totalSalary1=(c*d/100)+c;

        System.out.println(totalSalary1);

    }

}

class Employee {

    String Employeename;
    int employeeID;
    double basicSalary;
    int bonusPercentage ;
    boolean permanentEmployeeStatus;
}
