package List;

//Write a Java program to check whether a particular student name exists in the ArrayList.
import java.util.ArrayList;
import java.util.Arrays;


public class FindElement {

    static void main() {

        ArrayList<String> names=  new ArrayList(
                Arrays.asList("Arun", "Bala", "Kumar", "Ravi"));

        String searchName="Kumar";

        for(int i=0; i<names.size(); i++) {
            if(names.get(i).toLowerCase().contains(searchName.toLowerCase())) {
                System.out.println("kumar found in the ArrayList");

            }
        }
    }
}
