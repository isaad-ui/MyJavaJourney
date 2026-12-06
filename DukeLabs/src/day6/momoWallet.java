package day6;
import java.util.Scanner;

// Day 6: MoMo Wallet Simulator
// do-while -> menu (must show at least once)
// while    -> PIN attempts + re-asking for a valid amount
public class momoWallet {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double balance = 500.00;
    final String CORRECT_PIN = "1234";
    final double FEE_RATE = 0.01; // 1% fee on sends

    // ⭐ Bonus: PIN check, 3 tries max
    int attempts = 0;
    boolean unlocked = false;
    while (attempts < 3 && !unlocked) {
      System.out.print("Enter 4-digit PIN: ");
      String pin = scanner.next();
      if (pin.equals(CORRECT_PIN)) {
        unlocked = true;
      } else {
        attempts++;
        System.out.println("Wrong PIN. " + (3 - attempts) + " attempt(s) left.");
      }
    }
    if (!unlocked) {
      System.out.println("Too many wrong attempts. Account locked.");
      scanner.close();
      return;
    }

    int choice;
    do {
      System.out.println("\n1. Check balance");
      System.out.println("2. Send money");
      System.out.println("3. Deposit");
      System.out.println("4. Exit");
      System.out.print("Choose: ");
      choice = scanner.nextInt();

      switch (choice) {
        case 1:
          System.out.printf("Balance: GH₵%.2f%n", balance);
          break;

        case 2:
          System.out.print("Amount: ");
          double amount = scanner.nextDouble();
          // keep asking until amount > 0 and amount + fee fits in the balance
          while (amount <= 0 || amount + amount * FEE_RATE > balance) {
            if (amount <= 0) {
              System.out.println("Amount must be more than 0.");
            } else {
              System.out.printf("Insufficient funds (amount + 1%% fee = GH₵%.2f). Balance: GH₵%.2f%n",
                  amount + amount * FEE_RATE, balance);
            }
            System.out.print("Amount: ");
            amount = scanner.nextDouble();
          }
          double fee = amount * FEE_RATE;
          balance -= amount + fee;
          System.out.printf("Sent GH₵%.2f (fee GH₵%.2f). New balance: GH₵%.2f%n", amount, fee, balance);
          break;

        case 3:
          System.out.print("Amount: ");
          double deposit = scanner.nextDouble();
          while (deposit <= 0) {
            System.out.println("Amount must be more than 0.");
            System.out.print("Amount: ");
            deposit = scanner.nextDouble();
          }
          balance += deposit;
          System.out.printf("Deposited GH₵%.2f. New balance: GH₵%.2f%n", deposit, balance);
          break;

        case 4:
          System.out.printf("Goodbye! Final balance: GH₵%.2f%n", balance);
          break;

        default:
          System.out.println("Invalid choice. Pick 1-4.");
      }
    } while (choice != 4);

    scanner.close();
  }
}
