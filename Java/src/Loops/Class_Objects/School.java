/* Create two classes:

Student
- Declare student name.
- Create a void method displayResult(int mark).
- If mark is greater than or equal to 35, print Pass; otherwise Fail.
School
- Create an object.
- Use a for loop to process 5 students' marks.
- Call the method for each student. */

package Loops.Class_Objects;

public class School {

    static void main() {
        int mark1=56;
        int mark2=34;
        int mark3=66;
        int mark4=90;
        int mark5=34;

        Student objS= new Student();

        for(int i=1; i<=5; i++) {
            int mark=0;

            if(i==1) {
                objS.studentName="Poovu" ;
                objS.displayResult(mark1);
            } else if (i==2) {
                objS.studentName="prabhu";
                objS.displayResult(mark2);
            } else if (i==3) {
                objS.studentName="mani";
                objS.displayResult(mark3);
            } else if (i==4) {
                objS.studentName="raja";
                objS.displayResult(mark4);
            }
            else {
                objS.studentName="Aju";
                objS.displayResult(mark5);
            }

        }

    }


}



class Student {

    String studentName;

    public void displayResult(int mark) {
        if (mark >= 35) {
            System.out.println(studentName + " :  pass");
        } else {
            System.out.println(studentName + " :  fail");
        }
    }
}

