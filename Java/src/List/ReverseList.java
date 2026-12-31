package List;

import exception.ArrayAccess;

//Write a Java program to reverse the elements of an ArrayList without creating another List.

import java.util.*;

public class ReverseList {
    static void main() {

        List<Integer> num= new ArrayList<>(Arrays.asList(10,20,30,40));

        Collections.reverse(num);
        System.out.println(num);

        System.out.println("------------------");

//        for(int i=num.size()-1; i>=0; i--) {   // without collections.sort methods
//
//            System.out.println(num.get(i));


    }
}
