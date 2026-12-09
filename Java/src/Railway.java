public class Railway {

    public static void main() {

        Ticket ObjTicket=  new Ticket();
        Ticket ObjTicket1=  new Ticket();


        ObjTicket.passengerName="Aju" ;
        ObjTicket.trainNumber=34432L;
        ObjTicket.ticketPrice=150;
        ObjTicket.numberOfPassengers=3;
        ObjTicket.reservationStatus=false;
        ObjTicket.displayTicketDetails();

        int fare=ObjTicket.getTotalFare();
        System.out.println("TotalFare = "+ fare);


        ObjTicket1.passengerName="Dhiya" ;
        ObjTicket1.trainNumber=34432L;
        ObjTicket1.ticketPrice=150;
        ObjTicket1.numberOfPassengers=2;
        ObjTicket1.reservationStatus=false;
        ObjTicket1.displayTicketDetails();

        int fare1=ObjTicket.getTotalFare();
        System.out.println("TotalFare = "+fare1);


    }

}

class Ticket {

    String passengerName;
    long trainNumber;
    int ticketPrice;
    int numberOfPassengers;
    boolean reservationStatus;

    public void displayTicketDetails() {
        System.out.println("Ticket Details ;" + passengerName+"/n" + trainNumber+"/n"
                +ticketPrice+"/n"+numberOfPassengers +"/n"+reservationStatus);
    }

    public int getTotalFare() {
        return ticketPrice * numberOfPassengers;
    }
}
