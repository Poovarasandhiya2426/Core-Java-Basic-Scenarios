package List;

import java.util.ArrayList;
import java.util.List;

//Question: Write a Java program to retrieve the first, third and last elements from a List. get(), size()

public class AccessElementsIndex {

    static void main() {

        List<Integer> num= new ArrayList<>();

        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);

        System.out.println("FirstElement : "+ num.get(0));
        System.out.println("ThirdElement : "+ num.get(1));
        System.out.println("LastElement : "+ num.get(num.size()-1));

        System.out.println("--------------------------------------------");

      for(int i=0; i<num.size(); i++) {
           if(i==0) {
               System.out.println("FirstElement : "+num.get(i));
           }
           if(i==1) {
               System.out.println("ThirdElement : "+ num.get(i));
           }
           if(i==num.size()-1) {
               System.out.println("LastElement : "+ num.get(num.size()-1));
           }
       }
    }
}
