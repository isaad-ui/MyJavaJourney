package PAI;

public class CardPayment implements Payment {
  @Override
  public void processPayment() {
    System.out.println("Processing card payment.");
  }
  
}
