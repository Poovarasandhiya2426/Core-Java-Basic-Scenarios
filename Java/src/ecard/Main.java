
package ecard;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CardService service = new CardService();
        CardValidator validator = new CardValidator();

        ECard card = null;

        while (true) {

            System.out.println("\n===== E-CARD MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Card");
            System.out.println("2. Display Card");
            System.out.println("3. Send Card");
            System.out.println("4. Calculate Price");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    // Creating a card
                    case 1:

                        System.out.print("Enter Card ID: ");
                        int cardId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Sender Name: ");
                        String senderName = sc.nextLine();

                        System.out.print("Enter Receiver Name: ");
                        String receiverName = sc.nextLine();

                        System.out.print("Enter Card Type: ");
                        String cardType = sc.nextLine();

                        System.out.print("Enter Message: ");
                        String message = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        // Validating card details
                        validator.checkCardDetails(
                                senderName,
                                receiverName,
                                message,
                                cardType
                        );

                        // Creating card using CardService
                        card = service.createCard(
                                cardId,
                                senderName,
                                cardType,
                                receiverName,
                                message,
                                price,
                                false
                        );

                        System.out.println("Card created successfully!");

                        break;


                    // Displaying card information
                    case 2:

                        if (card == null) {

                            System.out.println("Please create a card first.");

                        } else {

                            service.displayCardInfo(card);
                        }

                        break;


                    // Sending card
                    case 3:

                        if (card == null) {

                            System.out.println("Please create a card first.");

                        } else if (card.isSent()) {

                            System.out.println("Card has already been sent.");

                        } else {

                            service.sendCards(card);
                        }

                        break;


                    // Calculating price
                    case 4:

                        if (card == null) {

                            System.out.println("Please create a card first.");

                        } else {

                            double finalPrice = service.calculatePrice(card);

                            System.out.println("Card Price: " + finalPrice);
                        }

                        break;


                    // Exiting application
                    case 5:

                        System.out.println("Thank you for using E-Card Management System!");

                        sc.close();

                        return;


                    default:

                        System.out.println("Invalid choice. Please try again.");

                }

            } catch (InvalidCardException e) {

                System.out.println("Validation Error: " + e.getMessage());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }
        }
    }
}
