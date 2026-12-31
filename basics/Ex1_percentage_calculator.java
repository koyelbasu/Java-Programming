package basics;

import java.util.Scanner;

public class Ex1_percentage_calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of subject 1: ");
        float sub1 = sc.nextFloat();
        System.out.println("Enter marks of subject 2: ");
        float sub2 = sc.nextFloat();
        System.out.println("Enter marks of subject 3: ");
        float sub3 = sc.nextFloat();
        System.out.println("Enter marks of subject 4: ");
        float sub4 = sc.nextFloat();
        System.out.println("Enter marks of subject 5: ");
        float sub5 = sc.nextFloat();
        float total_marks = sub1 + sub2 + sub3 + sub4 + sub5;
        float percentage = (total_marks / 500) * 100;
        System.out.println("Total Marks: " + total_marks);
        System.out.println("Percentage: " + percentage + "%");

    }
}
