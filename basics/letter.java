package basics;
import java.util.Scanner;
public class letter {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a name: ");
       String name = sc.nextLine();
       String letters = "Dear <name>, Thanks a lot!";
       String replaced = letters.replace("<name>", name);
       System.out.println(replaced);
   } 
}
