public class ParamPractice {

    public static void main(String[] args) {
       personDetails("poovu",27);
    }

    public static void personDetails(String name, int age) {
        System.err.println("name : " + name);
        System.err.println("age : " + age);
        int bornYear =  calculateYear(age);
        System.err.println("bornYear : " + bornYear);

    }

    public static int calculateYear(int age){
    int bornYear =    2026 - age;
    return bornYear;
    }

}
