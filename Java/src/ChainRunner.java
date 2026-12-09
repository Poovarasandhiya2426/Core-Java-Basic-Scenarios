public class ChainRunner {

    public static void main() {

        ValueChain objChain=  new ValueChain();

        int store= objChain.combineAll("xyz",24,3);
        System.err.println(store);

    }
}

class ValueChain {

    static String prefix;
    int baseNumber;

    public static String buildTag(String word, int code) {

        return prefix + word+" "+ code ;

    }

    public int combineAll(String word, int code, int extra) {

       String s = ValueChain.buildTag(word, code);
        baseNumber=extra;

        return extra;
    }
}
