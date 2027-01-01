package basics;
import java.util.Scanner;
public class expession {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of v: ");
        int v = sc.nextInt();
        System.out.println("Enter the value of u: ");
        int u = sc.nextInt();
        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.println("Enter the value of s: ");
        int s = sc.nextInt();
        float result = (float)(Math.pow(v, 2) - Math.pow(u, 2))/(2*a*s);
        System.out.println("The result is: " + result);
        sc.close();
    }
}
