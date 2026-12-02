package day4;
import java.util.Scanner;

public class MomoWithdrawlChecker {


  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
  System.out.println("Enter your Momo balance: ");
  double balance = sc.nextDouble();

  System.out.println("Enter the amount you want to withdraw: ");
  double withdrawAmount = sc.nextDouble();
  double fee;

  if(withdrawAmount <= 1000) {
    fee = withdrawAmount * 0.01;
  } else {
    fee = withdrawAmount * 0.0075;
  } 
  

  if (withdrawAmount <= 0) {
    System.out.println("Invalid amount");
  } else if (withdrawAmount > balance) {
    System.out.println("Insufficient balance");
  } else {
    System.out.println("Withdrawal successful" + " New balance: GHS " + (balance - withdrawAmount - fee));

  }
  System.out.println("fee calculated: GHS " + fee);
  
  sc.close();

  }



    // Implementation for Momo withdrawal checking
}