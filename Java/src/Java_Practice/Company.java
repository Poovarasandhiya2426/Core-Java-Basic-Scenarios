package Java_Practice;

public class Company {

    static void main() {

        Employee objE= new Employee();

        objE.name="Suriya";
        objE.salary=150000L;

        long bonus= objE.getBonus();
        System.out.println(bonus);
;    }


}

class Employee {

    String name;
    long salary;

    public long getBonus() {
        if(salary>=30000) {
            return 5000;
        }
        else {
            return 3000;
        }
    }

}
