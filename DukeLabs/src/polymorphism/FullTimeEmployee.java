package polymorphism;

public class FullTimeEmployee extends Employee {
  @Override
  public void calculateSalary() {
    System.out.println("Calculating salary for full-time employee.");
  }
  
}
