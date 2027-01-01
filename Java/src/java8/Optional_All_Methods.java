package java8;

import java.util.Optional;

public class Optional_All_Methods {
    static void main() {

        // 1. of()
        Optional<String> name = Optional.of("Arun");
        System.out.println("of(): " + name);

        // 2. get()
        System.out.println("get(): " + name.get());
    }
}
