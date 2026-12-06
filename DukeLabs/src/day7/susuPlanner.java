package day7;
import java.util.Scanner;

// Day 7: Susu Savings Planner
// for loop -> running total per week
// ⭐ Bonus: every 4th week the collector takes 1 day's contribution (weekly ÷ 7)
public class susuPlanner {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Weekly amount: ");
    double weekly = scanner.nextDouble();
    while (weekly <= 0) {
      System.out.println("Weekly amount must be more than 0.");
      System.out.print("Weekly amount: ");
      weekly = scanner.nextDouble();
    }

    System.out.print("Weeks: ");
    int weeks = scanner.nextInt();
    while (weeks <= 0) {
      System.out.println("Weeks must be at least 1.");
      System.out.print("Weeks: ");
      weeks = scanner.nextInt();
    }

    double total = 0;      // lives outside the loop so it keeps growing
    double totalFees = 0;

    for (int week = 1; week <= weeks; week++) {
      if (week % 4 == 0) { // fee week
        double fee = weekly / 7;
        total += weekly - fee;
        totalFees += fee;
        System.out.printf("Week %d: GH₵%.2f (fee: GH₵%.2f)%n", week, total, fee);
      } else {
        total += weekly;
        System.out.printf("Week %d: GH₵%.2f%n", week, total);
      }
    }

    System.out.printf("Total saved after %d weeks: GH₵%.2f%n", weeks, total);
    System.out.printf("Total fees paid: GH₵%.2f%n", totalFees);

    scanner.close();
  }
}
