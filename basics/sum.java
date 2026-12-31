package basics;
import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
        System.out.println("Sum of three numbers");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num1: ");
        float num1 = sc.nextFloat();
        System.out.println("Enter num2: ");
        float num2 = sc.nextFloat();
        System.out.println("Enter num3: ");
        float num3 = sc.nextFloat();
        float sum = num1 + num2 + num3;
        System.out.println("Sum of three numbers: " + sum);
    }
}
