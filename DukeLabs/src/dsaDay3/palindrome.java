package dsaDay3;
public class palindrome {
  public static void main(String[] args) {

    String [] names = {"madam","hello","level","java"};

  
  for(int i = 0; i< names.length;i++){
    String word = names[i];

    int left = 0;
    int right = names.length -1 ;

    boolean isPalindrome = true;
    while (left < right){
      if(word.charAt(left) != word.charAt(right)){
        isPalindrome = false;
        break;
      }
      left++;
      right--;
     }
     System.out.println(word + ":" + isPalindrome);
    

  }
    
  }

  
  
}

