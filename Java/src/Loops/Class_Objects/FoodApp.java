package Loops.Class_Objects;

public class FoodApp {
    static void main() {

        FoodOrder objFood= new FoodOrder();

        for(int i=0; i<=5; i++) {

            double orderAmount = 0;
            String deliveryType = "";

            if (i == 1) {
                orderAmount = 300;
                deliveryType = "Express";
            }
            else if (i == 2) {
                orderAmount = 600;
                deliveryType = "Normal";
            }
            else if (i == 3) {
                orderAmount = 450;
                deliveryType = "Normal";
            }
            else if (i == 4) {
                orderAmount = 250;
                deliveryType = "Express";
            }
            else {
                orderAmount = 800;
                deliveryType = "Express";
            }

            double deliveryCharge = objFood.calculateDeliveryCharge(orderAmount, deliveryType);

            double finalBill = orderAmount + deliveryCharge;

            System.out.println("Customer ID: " + i);
            System.out.println("Order Amount: " + orderAmount);
            System.out.println("Delivery Type: " + deliveryType);
            System.out.println("Delivery Charge: " + deliveryCharge);
            System.out.println("Final Bill: " + finalBill);
            System.out.println("----------------------");
        }
    }
}

class FoodOrder {

    double deliveryCharge;


    public  double calculateDeliveryCharge(double orderAmount, String deliveryType) {

    if(orderAmount>=500) {
        return 0 ;
    }

    else if(deliveryType.equalsIgnoreCase("Express")) {
       return deliveryCharge=80;
    }
    else {
       return deliveryCharge=40;
    }


    }
}