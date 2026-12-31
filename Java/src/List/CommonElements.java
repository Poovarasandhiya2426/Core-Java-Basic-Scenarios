package List;

import java.net.StandardSocketOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Write a Java program to identify common elements between two ArrayLists.
public class CommonElements {

    static void main() {

        List<Integer> num1= new ArrayList<>(Arrays.asList(10,20,30,40));
        List<Integer> num2= new ArrayList<>(Arrays.asList(60,50,30,40));

        List<Integer> commonElements = new ArrayList<>();

        for(int i=0; i<num1.size(); i++) {
           if(num2.contains(num1.get(i))){

               commonElements.add(num1.get(i));

           }
        }
        System.out.println("Common Elements "+ commonElements);



    }
}
