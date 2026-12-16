package Array.basics;

/*1. Store Student Marks
    - Create an integer array to store 5 student marks.
    - Print all marks using a for loop.

 */

public class StoreStudentMarks {

    static void main() {

        int[] marks={56,55,66,77,98};

        for(int i=0; i<marks.length; i++) {

            System.out.println("Student " + (i+1) + " mark = " +marks[i]);
        }

    }
}
