package List;

import java.util.ArrayList;
import java.util.List;

//Write a Java program to remove the student named Aju from a List
public class RemoveElement {

    static void main() {

        List<String> names=new ArrayList<>();

        names.add("Flower");
        names.add("Dhiya");
        names.add("Aju");

        for(int i=0; i<names.size(); i++) {
            if(names.get(i).equalsIgnoreCase("Aju")){
                names.remove(names.get(i));
            }
        }

        System.out.println(names);

    }
}
