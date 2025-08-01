package TASKS;

import java.util.Scanner;

public class ArithematicOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number:");
        int x = sc.nextInt();

        System.out.print("Enter second number:");
        int y = sc.nextInt();

        System.out.println("Addition=" + (x+y));
        System.out.println("Subtraction=" + (x-y));
        System.out.println("Multiplication=" + (x*y));
        System.out.println("Division=" + (x/y));
        System.out.println("Modulus=" + (x%y));
    }
}
