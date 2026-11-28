package polymorphism;

public class main {
  public static void main(String[] args) {
   Employee emp1 = new FullTimeEmployee();
  Employee emp2 = new PartTimeEmployee();

  emp1.calculateSalary(); // Output: Calculating salary for full-time employee.
  emp2.calculateSalary(); // Output: Calculating salary for part-time employee.
 }
}