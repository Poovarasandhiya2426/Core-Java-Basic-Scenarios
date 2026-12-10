package Java_Practice;

public class Hospital {

    static void main() {

        Patient objP= new Patient();
        String priority=objP.getPatientPriority(30,99);

        System.out.println(priority);


    }
}

class Patient {

    public String getPatientPriority(int age, double temperature){
        if (temperature>102 || age>65) {
            return "High Priority" ;
        } else if (temperature>100) {
            return "medium priority" ;

        }

        else  {
            return "normal";
        }
    }
}