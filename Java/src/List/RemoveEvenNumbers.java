package List;

//Write a Java program to remove all even numbers from an ArrayList and display only odd numbers.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveEvenNumbers {
    static void main() {

        List<Integer> num1= new ArrayList<>(Arrays.asList(11,20,31,40));

        List<Integer> OddElements= new ArrayList<>();


        for(int i=0; i< num1.size(); i++) {
            if(num1.get(i)%2!=0) {

              OddElements.add(num1.get(i));
            }
        }

        System.out.println(OddElements);

    }
}
