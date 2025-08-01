package TASKS;

import java.util.Scanner;

public class AsciToint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        int asciiValue = (int) ch;

        System.out.println("Character: " + ch);
        System.out.println("Ascii value: " + asciiValue);
        System.out.println("Integer: " + asciiValue);

        sc.close();
    }
}
