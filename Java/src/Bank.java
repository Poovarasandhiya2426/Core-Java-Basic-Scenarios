public class Bank {
    public static void main() {

        BalanceProvider ObjBalanceProvider=  new BalanceProvider();

        double store =ObjBalanceProvider.getBalance();

        System.out.println(store);

    }
}
class BalanceProvider {

   public double getBalance() {
       return 2500.00d;
   }
}
