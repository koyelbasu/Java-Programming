package basics;
import java.util.Scanner;
public class cgpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of sub1: ");
        float sub1 = sc.nextFloat();
        System.out.println("Enter marks of sub2: ");
        float sub2 = sc.nextFloat();
        System.out.println("Enter marks of sub3: ");
        float sub3 = sc.nextFloat();
        float total = sub1 + sub2 + sub3;
        float percentage = ((total/300)*100);
        float cgpa = (percentage/9.5f);
        System.out.println("cgpa: " +cgpa);
    }
}
