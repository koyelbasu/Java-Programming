package basics;
import java.util.Scanner;
public class encryption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a grade: ");
        float grade = sc.nextFloat();
        System.out.println("The grade is: " + grade);

        float encrypted_grade = grade + 8;
        System.out.println("The encrypted grade is: " + encrypted_grade);

        float decrypted_grade = encrypted_grade - 8;
        System.out.println("The decrypted grade is: " + decrypted_grade);
        sc.close();

    }
}
