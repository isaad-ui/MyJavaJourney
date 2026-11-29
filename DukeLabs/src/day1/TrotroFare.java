package day1;

public class TrotroFare {

  
  
  
  public static void main(String[] args) {
    String route = "Madina - Circle";
    int passengers = 3;
    double farePerPerson = 8.50;
    boolean paidWithMomo = true;
    final double STATION_FEE = 0.50;
    double totalFare = passengers * farePerPerson + STATION_FEE;

    if (paidWithMomo) {
      totalFare *= 1.01;
      // Add 1% fee for MoMo payment

    }

    System.out.println("Route: " + route);
    System.out.println("Passengers: " + passengers);
    System.out.println("Fare for each: GHS " + farePerPerson);
    System.out.println("Station Fee: GHS " + STATION_FEE);
    System.out.println("Total : GHS " + (int)totalFare);
    System.out.println("Paid with MoMo: " + paidWithMomo);
  }

}
