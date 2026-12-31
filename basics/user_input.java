package basics;
import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        System.out.println("Taking Input From the User");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number 1: ");
        int a = sc.nextInt();
        System.out.println("Enter Number 2: ");
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("The Sum of the numbers: " + sum);
        sc.close();
        
    }
}