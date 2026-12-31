package List;

//Write a Java program to update the second student's name from Bala to Karthik.

import java.util.ArrayList;
import java.util.List;

public class UpdateElement {
    static void main() {

        List<String> names=  new ArrayList<>();

        names.add("Siva");
        names.add("Bala");

for(int i=0; i<names.size(); i++) {
   if(names.get(i).equalsIgnoreCase("Bala")){
       names.set(i,"Karthik");
   }
    }

System.out.println(names);

    }
}
