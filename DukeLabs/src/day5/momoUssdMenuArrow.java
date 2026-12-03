package day5;
import java.util.Scanner;

// Version 2: same program using arrow -> switch syntax (no break needed)
public class momoUssdMenuArrow {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double balance = 100.00;
    boolean running = true;

    while (running) {
      System.out.println("1. Send Money");
      System.out.println("2. Buy Airtime");
      System.out.println("3. Check Balance");
      System.out.println("4. Exit");
      System.out.print("Choose: ");

      int choice = scanner.nextInt();

      switch (choice) {
        case 1 -> {
          String network = pickNetwork(scanner);
          if (network == null) {
            System.out.println("Invalid network");
          } else {
            System.out.print("Enter recipient number: ");
            String recipient = scanner.next();
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            double fee = amount * 0.01;
            double total = amount + fee;
            if (amount <= 0) {
              System.out.println("Invalid amount");
            } else if (total > balance) {
              System.out.println("Insufficient balance");
            } else {
              balance -= total;
              System.out.printf("GH₵%.2f sent to %s (%s). Fee: GH₵%.2f. New balance: GH₵%.2f%n",
                  amount, recipient, network, fee, balance);
            }
          }
        }
        case 2 -> {
          String network = pickNetwork(scanner);
          if (network == null) {
            System.out.println("Invalid network");
          } else {
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            if (amount <= 0) {
              System.out.println("Invalid amount");
            } else if (amount > balance) {
              System.out.println("Insufficient balance");
            } else {
              balance -= amount;
              System.out.printf("%s airtime of GH₵%.2f bought. New balance: GH₵%.2f%n",
                  network, amount, balance);
            }
          }
        }
        case 3 -> System.out.printf("Your balance is GH₵%.2f%n", balance);
        case 4 -> {
          System.out.println("Goodbye!");
          running = false;
        }
        default -> System.out.println("Invalid option");
      }
      System.out.println();
    }

    scanner.close();
  }

  // Bonus: switch expression on a String returns the network directly
  static String pickNetwork(Scanner scanner) {
    System.out.print("Network (MTN / Telecel / AT): ");
    String input = scanner.next().toUpperCase();
    return switch (input) {
      case "MTN" -> "MTN";
      case "TELECEL" -> "Telecel";
      case "AT" -> "AT";
      default -> null;
    };
  }
}
