package TASKS;

import java.util.Scanner;

public class LogicalOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number:");
        int x = sc.nextInt();

        if (x%3 == 0 && x%5 == 0) {
            System.out.println(x+" is divisible by both 3 and 5.");
        } else {
            System.out.println(x+" is not divisible by both 3 and 5.");
        }
    }
}