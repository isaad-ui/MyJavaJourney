package day2;
public class TrotroFareSplitter {
  public static void main(String[] args) {
    int passengers = 23;
    int seatsPerTrotro = 6;
    double farePerPassenger = 7.5;
    int fullTrotros = passengers / seatsPerTrotro;
    int remainingPassengers = passengers % seatsPerTrotro;
    double totalFare = passengers * farePerPassenger;
    boolean passengerCountEven = passengers % 2 == 0;
    int totalTrotros = (passengers + seatsPerTrotro - 1) / seatsPerTrotro; // Ceiling division to account for remaining passengers

    int x = 5;

    System.out.println("Full Trotros: " + fullTrotros);
    System.out.println("Passengers left over: " + remainingPassengers);
    System.out.println("Total fare : " + totalFare);
    System.out.println("Is the passenger count even? " + passengerCountEven);
    System.out.println("Total Trotros needed: " + totalTrotros);

    System.out.println("post increment: " + x++);
    System.out.println("pre increment: " + ++x);
  }
    
}
