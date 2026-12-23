package exception;

import java.util.Scanner;

public class NullString {

    static void main() {

        String name=null;

        try {
            System.out.println(name.toUpperCase());
        }
        catch (NullPointerException nl) {
            System.out.println("Error Message : "+nl.getMessage());
        }


    }
}
