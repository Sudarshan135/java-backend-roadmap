//30 December 2026
package com.learning.phase01.basics.day01;

public class SwapNumbers {
   public static void main(String[] args) {
      //swapping logic
      int a = 15, b = 30;
      System.out.println("Approach 1: Using temporary variable");
      System.out.printf("a = %d | b = %d%n", a, b);

      int temp = a;
      a = b;
      b = temp;

      System.out.println("\nafter swapping");
      System.out.printf("a = %d | b = %d%n", a, b);

      System.out.println("Approach 2: Without temporary variable");// here the exchanged values will be used
      System.out.printf("a = %d | b = %d%n", a, b);
      a = a + b;
      b = a - b;
      a = a - b;

      System.out.println("after swapping");
      System.out.printf("a = %d | b = %d%n", a, b);
   }
}
