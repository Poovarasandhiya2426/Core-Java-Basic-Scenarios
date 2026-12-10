package Java_Practice;

public class Consumer {

    static void main() {

        Electricity objE= new Electricity();
        objE.rate=50;
        objE.calculateBill(250);

    }
}

class Electricity {

    int rate;

    public void calculateBill(int units){
        if(units<=100) {
            rate= rate+2;
            System.out.println(rate);
        } else if (units<=200) {
            rate= rate+3;
            System.out.println(rate);
        }

        else {
            rate=rate+5;
            System.out.println(rate);
        }
    }
}


