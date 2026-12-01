package day3;
import java.util.Scanner;

public class MomoTransferReceipt {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    System.out.println("Sender:");
    String sender = scanner.nextLine();
    System.out.println("Receiver:");
    String receiver = scanner.nextLine();
    System.out.println("Enter your balance:");
    double balance = scanner.nextDouble();


    System.out.println("Amount to send:");
    double amount = scanner.nextDouble();

    scanner.nextLine();

    if (amount <= 0) {
      System.out.println("Invalid amount");
      scanner.close();
      return;
    }

    double fee = amount * 0.01;
    double total = fee + amount;
    if( total > balance){

      System.out.println("Insufficient balance");
      scanner.close();
      return;
    }

    System.out.println("Reference:");
    String reference = scanner.nextLine();



    System.out.println("----RECEIPT----");
    System.out.println("From: " + sender);
    System.out.println("To: " + receiver);
    System.out.printf("Amount: GHS %.2f%n", amount);
    System.out.printf("Fee (1%%): GHS %.2f%n", fee);
    System.out.printf("Total: GHS %.2f%n", total);
    System.out.println("Ref: " + reference);

    scanner.close();
  }

}
