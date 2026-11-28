public class Lecturer extends Person {
  String employeeId;


  public  Lecturer(String name, int age, String employeeId) {
    super(name, age);
    this.employeeId = employeeId;
  }

  public void teach() {
    System.out.println(name + " is teaching.");

  }
  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.println("Employee ID: " + employeeId);
  }
}
