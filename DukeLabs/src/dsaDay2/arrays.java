package dsaDay2;
public class arrays{
  public static void main(String[] args) {
    int[] numbers = {12, 24, 36, 48, 60};

    System.out.println(numbers[0]); // Accessing the first element
    System.out.println(numbers[numbers.length-1]); // Accessing the last element

    numbers[1] = 100; // Modifying the second element

    for(int i = 0; i < numbers.length; i++) {
      System.out.println(numbers[i]); // Printing all elements
    }
    
    
  }
}