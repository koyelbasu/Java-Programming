package basics;
import java.util.Scanner;
public class Detection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = sc.nextLine();
        if (input.indexOf("  ") != -1) {
            System.out.println("Double spaces found.");
        } else {
            System.out.println("No double spaces found.");
        }

        if (input.indexOf("   ") != -1) {
            System.out.println("Triple spaces found.");
        } else {
            System.out.println("No triple spaces found.");
        }
    }
}
