/*
Product Stock Management

Create two classes:

Product
- Declare product name and available stock.
- Create a void method checkStock(int requestedQuantity).
- If requested quantity is less than or equal to zero, print Invalid Quantity.
- If requested quantity is greater than available stock, print Out of Stock.
- Otherwise, deduct stock and display remaining stock.
Inventory
- Create an object.
- Use a for loop to process 5 customer orders.
- Pass requested quantities.
 */

package Loops.Class_Objects;

public class Inventory {

    static void main() {

        Product objProd = new Product();

        objProd.productName = "Maxi";
        objProd.availableStock = 500;

        for (int i=1; i<=5; i++) {

            int requestedQuantity = 0;

            if (i == 1) {
                requestedQuantity = 10;
            } else if (i == 2) {
                requestedQuantity = 20;
            } else if (i == 3) {
                requestedQuantity = 5;

            } else if (i == 4) {
                requestedQuantity = 35;
            } else {
                requestedQuantity = 5;
            }


            System.out.println("Customer ID: " + i);
            objProd.checkStock(requestedQuantity);
            System.out.println("------------------");
        }
    }
}

class Product {

   String productName;
    int availableStock;

    public void checkStock(int requestedQuantity) {

        if(requestedQuantity<=0) {
            System.out.println("Invalid Quantity");
        }
        else if (requestedQuantity>availableStock) {
            System.out.println("Out of Stock");
        }
        else {
            availableStock=availableStock-requestedQuantity ;

            System.out.println("Product: " + productName);
            System.out.println("Remaining Stock: " + availableStock);
        }

    }
}


