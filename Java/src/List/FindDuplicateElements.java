package List;

//Write a Java program to identify duplicate numbers in an ArrayList.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindDuplicateElements {

    static void main() {

        ArrayList<Integer> number= new ArrayList<>(Arrays.asList(1,2,3,4,5,1,2));

        Set<Integer> unique= new HashSet<>();


       for(int i=0; i<number.size(); i++) {

           if(!unique.add(number.get(i))) {
               System.out.println("Duplicate : "+number.get(i));
           }
       }


    }
}
