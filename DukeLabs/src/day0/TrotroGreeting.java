package day0;

public class TrotroGreeting {
  String route;
  double fare;

  public TrotroGreeting(String route, double fare) {
    this.route = route;
    this.fare = fare;
  }


  public void Ticket(){
    System.out.println("Accra Trotro!");
    System.out.println("Route: " + this.route);
    System.out.println("Fare: GHS " + this.fare);
    System.out.println("Enjoy your ride!");
  
  }
  
}
