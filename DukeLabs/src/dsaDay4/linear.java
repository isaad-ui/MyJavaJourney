package dsaDay4;
public class linear{
  public static void main(String[] args) {
   
    int[] numbers = {15, 25, 35, 45, 55, 65};
    int target = 100;
    for(int i = 0; i < numbers.length; i++) {
      if(numbers[i] == target) {
        System.out.println("Target found at index: " + i);
        return;
      }
    }
    System.out.println("Number not found");
  }
}