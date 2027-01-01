package java8;

/*
Print employee names starting with A

Input: Arun, Priya, Ajay, Ravi

Expected output: Arun Ajay
 */

import java.util.Arrays;
import java.util.List;

public class Print_StartsWith_Lambda {
    static void main() {

        List<String> names= Arrays.asList("Arun", "Priya", "Ajay", "Ravi");

        names.forEach(x->{
            if(x.startsWith("A")) {
                System.out.println(x);
            }
        });

    }
}
