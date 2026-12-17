/*
11. Total Student Marks
- Store 5 subject marks in an array.
- Calculate the total marks using a for loop.
- Print the total and average..
 */
package Array.ForLoop;

import java.util.Scanner;

public class TotalStudentMarks {

    static void main() {

        Scanner sc = new Scanner(System.in);

        int total=0;
        int average;

        int[] marks=new int[5];

        System.out.println("Enter the Student Marks ");

        for(int i=0; i<marks.length; i++) {

            marks[i]=sc.nextInt();
            total= total+marks[i];
        }

        System.out.println("total = "+total);
        System.out.println("average = "+total/5);

    }
}
