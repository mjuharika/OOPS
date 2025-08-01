package TASKS;

import java.util.Scanner;

public class Studentinfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter roll number:");
        int roll = sc.nextInt();

        System.out.println("Enter age:");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter gender:");
        String gender = sc.nextLine();

        System.out.println("Enter percentage:");
        double percent = sc.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + roll);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Percentage: " + percent + "%");

        sc.close();
    }
}
