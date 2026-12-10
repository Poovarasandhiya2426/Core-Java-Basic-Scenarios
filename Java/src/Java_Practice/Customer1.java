package Java_Practice;

public class Customer1 {

    static void main() {

        FoodOrder objF= new FoodOrder();

        objF.calculateDeliveryCharge(600,"Express");

    }
}

class FoodOrder {
    public void calculateDeliveryCharge(double orderAmount, String deliveryType) {

        double deliveryCharge;
        double totalAmount;

        if(orderAmount>=500) {
            deliveryCharge = 0;
        }
        else if (deliveryType.equalsIgnoreCase("Express")) {
        deliveryCharge=80;

        }
        else {
            deliveryCharge=40;
        }

        totalAmount= orderAmount+ deliveryCharge ;

        System.out.println("Order Amount: Rs." + orderAmount);
        System.out.println("Delivery Type: " + deliveryType);
        System.out.println("Delivery Charge: Rs." + deliveryCharge);
        System.out.println("Total Amount: Rs." + totalAmount);
    }
}

