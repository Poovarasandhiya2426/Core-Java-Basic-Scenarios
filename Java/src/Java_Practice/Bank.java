package Java_Practice;

public class Bank {

    static void main() {

        Loan objL= new Loan();
        String status=objL.checkEligibility(35000,600);
        System.out.println(status);

    }
}

class Loan {
    public String checkEligibility(double salary, int creditScore){
        if(salary>=40000 && creditScore>=700) {
            return  "Loan Approved" ;
        } else if (salary>=25000 && creditScore>=700) {
            return "Conditional Approval" ;
        }
        else {
            return "rejected";
        }
    }
}