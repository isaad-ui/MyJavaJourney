package PAI;

public class main {
  public static void main(String[] args) {
    Payment cardPayment = new CardPayment();
    Payment mobileMoneyPayment = new MobileMoneyPayment();

    cardPayment.processPayment(); // Output: Processing card payment.
    mobileMoneyPayment.processPayment(); // Output: Processing mobile money payment.
  }
}
