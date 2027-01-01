package basics;
import java.util.Scanner;
public class lowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String lowercaseString = input.toLowerCase();
        System.out.println("Lowercase string: " + lowercaseString);
    }
}
