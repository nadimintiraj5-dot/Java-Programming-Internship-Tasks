// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class Calculator {
   public Calculator() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("===== SIMPLE CALCULATOR =====");
      System.out.print("Enter first number: ");
      double var2 = var1.nextDouble();
      System.out.print("Enter second number: ");
      double var4 = var1.nextDouble();
      System.out.println("\n1. Addition");
      System.out.println("2. Subtraction");
      System.out.println("3. Multiplication");
      System.out.println("4. Division");
      System.out.print("Enter your choice: ");
      int var6 = var1.nextInt();
      switch (var6) {
         case 1:
            System.out.println("Result = " + (var2 + var4));
            break;
         case 2:
            System.out.println("Result = " + (var2 - var4));
            break;
         case 3:
            System.out.println("Result = " + var2 * var4);
            break;
         case 4:
            if (var4 != (double)0.0F) {
               System.out.println("Result = " + var2 / var4);
            } else {
               System.out.println("Cannot divide by zero.");
            }
            break;
         default:
            System.out.println("Invalid choice!");
      }

      var1.close();
   }
}

    

