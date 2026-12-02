package dsaDay4;

public class binary {
  public static void main(String[] args) {
    int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40};

    int target = 30;
    int low = 0;
    int high = numbers.length - 1;

    while (low <= high) {
      int mid = (low + high) / 2;

      if (numbers[mid] == target) {
        System.out.println("Target found at index: " + mid);
        return;
      } else if (numbers[mid] < target) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    System.out.println("Number not found");

  }
}
