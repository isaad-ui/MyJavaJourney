package polymorphism;

public class PartTimeEmployee extends Employee {
  @Override
  public void calculateSalary() {
    System.out.println("Calculating salary for part-time employee.");
  }
}
