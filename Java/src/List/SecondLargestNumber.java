package List;

//Write a Java program to find the second largest distinct number in an ArrayList.

import java.util.*;

public class SecondLargestNumber {

    static void main() {

        List<Integer> num = new ArrayList<>(Arrays.asList(2, 3, 4, 5,1));

        Collections.sort(num);  //1,2,3,4,5


        int max1 = num.get(num.size()-1);   //index last element
        int max2 = 0;



        for (int i = 0; i < num.size(); i++) {
            if (num.get(i) < max1) {
                max2 = num.get(i);

            }
        }

            System.out.println("Second Largest Number : " + max2);
        }
    }
