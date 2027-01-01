package basics;
import java.util.Scanner;
public class comparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number: ");
        float num = sc.nextFloat();

        float a = 60;

        if(num > a){
            System.out.println("Your entered number is greater than 60.");
        }
        else{
            System.out.println("Your entered number is not greater than 60.");
        }

    }    
}
