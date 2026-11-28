package PAI;

import java.nio.file.Path;
import java.security.Policy.Parameters;

public class MobileMoneyPayment implements Payment {
  @Override
  public void processPayment() {
    System.out.println("Processing mobile money payment.");
  }
  
}
