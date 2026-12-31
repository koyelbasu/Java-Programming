package basics;
import java.util.Scanner;
public class conversation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter kilometer: ");
        float kilo = sc.nextFloat();
        float meters = (kilo*1000);
        System.out.println("After transfering into meyers: " + meters);
    }
}
