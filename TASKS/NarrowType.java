package TASKS;
import java.util.Scanner;

public class NarrowType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter double: ");
        double d = sc.nextDouble();
        
        int i = (int) d;  // explicit narrowing conversion
        
        System.out.println("Original double: " + d);
        System.out.println("Converted int: " + i);
        
        sc.close();
    }
}
