/*

Project 1 – Student Management System

Create these classes:
1. Student
2. StudentManagement
3. Main
Student class:

Variables:
- Student ID
- Student Name
- Age
- 3 Subject Marks
- Total Marks
- Average
Methods:
- displayStudentDetails() – Void method.
- calculateTotal() – Return method.
- calculateAverage() – Return method.
- checkResult() – Pass or Fail using if-else.
- getGrade() – Return grade.
StudentManagement class:
- Store 5 students using arrays.
- Use for loop to display all student details.
- Calculate total and average.
- Display Pass/Fail.
- Count total passed and failed students.
- Find highest mark.
OOPS concepts:
- Class and Object
- Constructor
- Encapsulation
- Methods
 */

package mini_projects;

public class StudentMain {
    static void main() {

        StudentManagement management = new StudentManagement();

        management.addStudent();
        management.displayStudents();

    }
}

class Student {

    private int studentID;
    private String studentName;
    private int age;
    private int[] subjectMarks;


    Student(int studentID, String studentName, int age, int[] subjectMarks) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.age = age;
        this.subjectMarks = subjectMarks;
    }

    public int calculateTotal() {
        int total = 0;
        for (int i = 0; i < subjectMarks.length; i++) {
            total = total + subjectMarks[i];
        }

        return total;
    }

    public double calculateAverage() {
        double average = calculateTotal() / (double) subjectMarks.length;
        return average;
    }

    public String checkResult() {
        for (int i = 0; i < subjectMarks.length; i++) {
            if (subjectMarks[i] < 35) {
                return "fail";
            }
        }
                return "pass";
            }


    public String getGrade() {
            if(checkResult().equalsIgnoreCase("Fail")) {
                return "No grade" ;
            }
            else if (calculateTotal()>250) {
                return " A Grade" ;
            }
            else if (calculateTotal()>200) {
                return " B grade" ;
            }
            else {
                return  "C grage";
            }
    }

    public void displayStudentDetails() {

        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Age: " + age);
        System.out.println("Total: " + calculateTotal());
        System.out.println("Average: " + calculateAverage());
        System.out.println("Result: " + checkResult());
        System.out.println("Grade: " + getGrade());
    }




}

class StudentManagement {


 Student[] studentArray= new Student[5];

 public void addStudent() {

     studentArray[0] = new Student(101, "Arun", 20, new int[]{80, 90, 85});

     studentArray[1] = new Student(102, "Bala", 21, new int[]{70, 65, 80});

     studentArray[2] = new Student(103, "Kumar", 20, new int[]{30, 80, 90});

     studentArray[3] = new Student(104, "Ravi", 22, new int[]{90, 95, 85});

     studentArray[4] = new Student(105, "Siva", 21, new int[]{60, 70, 75});

 }

 void displayStudents() {

     int passCount=0;
     int failCount=0;
     int highestMark=0;
     for (int i = 0; i < studentArray.length; i++) {

         studentArray[i].displayStudentDetails();

         if(studentArray[i].checkResult().equalsIgnoreCase("pass")) {
             passCount++;
         }
         else {
             failCount++;
         }

         if(studentArray[i].calculateTotal()>highestMark) {
             highestMark=studentArray[i].calculateTotal();
         }
     }

     System.out.println("Total Passed: " + passCount);

     System.out.println("Total Failed: " + failCount);

     System.out.println("Highest Total Mark: " + highestMark);


 }
}



