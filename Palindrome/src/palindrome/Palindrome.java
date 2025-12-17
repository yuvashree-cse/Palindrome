import java.util.Scanner;

public class Palindrome{
  public static void main(String[] args) {
      
      Scanner sc = new Scanner(System.in);
      
      System.out.println("To Print Palindrome:");
      System.out.println("1. For String");
      System.out.println("2. for Number");
      System.out.print("Enter your choice: ");
      int choice = sc.nextInt();
      switch(choice){
          
          case 1:
              
              System.out.print("\nEnter a String: ");
              String str = sc.next();
              String reverseStr = "";
              int strLength = str.length();
              
              for (int i = (strLength - 1); i >=0; --i) {
                  reverseStr = reverseStr + str.charAt(i);}
              
              if (str.toLowerCase().equals(reverseStr.toLowerCase())) {
                  System.out.println(str + " is a Palindrome String.");}
              
              else {
                  System.out.println(str + " is not a Palindrome String.");}
              
              break;
              
          case 2:
                  System.out.print("\nEnter a number: ");
                  int num = sc.nextInt();
                  int reversedNum = 0, remainder;
                  int originalNum = num;
                  
                  while (num != 0){
                      remainder = num % 10;
                      reversedNum = reversedNum * 10 + remainder;
                      num /= 10;}
                  
                  if (originalNum == reversedNum){
                      System.out.println(originalNum + " is a Palindrome Number.");}
                  
                  else{
                      System.out.println(originalNum + " is not a Palindrome Number.");}
                  break;}}}