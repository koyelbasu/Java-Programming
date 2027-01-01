package basics;
import java.util.Scanner;
public class replacing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println(input.replace(' ', '_'));
        sc.close();

}
}