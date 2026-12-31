package basics;
import java.util.Scanner;
public class boolean_check {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        if (sc.hasNextInt()){
            int num = sc.nextInt();
            System.out.println(num + " It is an integer.");
        } else {
            System.out.println("It is not an integer.");
        }
}}

//System.out.println(sc.hasNextInt()); 