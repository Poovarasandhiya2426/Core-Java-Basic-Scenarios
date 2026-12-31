package List;

import java.util.ArrayList;
import java.util.List;

public class AddElements {

    static void main() {

        List<String> names= new ArrayList<>();

        names. add("Suriya");
        names.add("Nalini");
        names.add("Poovu");
        names.add("Dhiya");

        for(int i=0; i<names.size(); i++) {
            System.out.println(names.get(i));
        }
    }
}
