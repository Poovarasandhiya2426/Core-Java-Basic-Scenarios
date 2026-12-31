package List;

import java.util.HashMap;
import java.util.Map;

public class HashMap_Example {

    static void main() {

        Map<Integer, String> names= new HashMap<>();

        names.put(01,"Poovu");
        names.put(02,"Suriya");
        names.put(03,"Nishanth");

        System.out.println(names);

        names.remove(03);
        System.out.println(names);

        names.put(02,"Dhiya");
        System.out.println(names);

        System.out.println(names.get(1));

        //for each

        names.forEach((x,y)-> {

            System.out.println(x + " "+ y);
        });

        //values

        names.values().forEach(y-> {
        System.out.println(y);
        });

        //keySet()

        names.keySet().forEach(y-> {
            System.out.println(y + " "+names.get(y));
        });

        //entrySet()

        names.entrySet().forEach(x-> {

            System.out.println(x.getKey() +" "+x.getValue());
        });





    }
}
