import java.util.regex.*;
import java.util.Scanner;
public class Exercise5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Question 1");
        System.out.println("Enter Three number:");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
        System.out.println("The smallest value is "+smallest(num1,num2,num3));

        System.out.println("\nQuestion 2");
        System.out.println("Enter any number:");
        int ch =input.nextInt();
        checknum(ch);

        System.out.println("\nQuestion 3");
        System.out.println("A password must have at least ten carchtar \nAccept only letters and digits \nMost cuntain be at 2 digit");
        System.out.println("Enter a password:");
        String clean = input.nextLine();
        String pass = input.nextLine();

        if (checkpass(pass)==true){
            System.out.println("Password is valid :"+pass);
        }else {
            System.out.println("Sorry password not valid");
        }
    }

    public static int smallest(int n1, int n2, int n3) {
        if (n1 < n2 && n1 < n3) {
            return n1;
        } else if (n2 < n1 && n2 < n3) {
            return n2;
        } else {
            return n3;
        }
    }

    public static void checknum(int cn) {
        if (cn < 0) {
            System.out.println("Number is negative");
        } else if (cn > 0) {
            System.out.println("Number is positive");
        } else {
            System.out.println("Number is zero");
        }
    }

    public static boolean checkpass(String pass) {
        if (pass.length() < 10) {
            return false;
        }
        if (!pass.matches("[a-zA-Z0-9]+")) {
            return false;
        }
        int dig = 0;
        for (int i = 0; i < pass.length(); i++) {
            if (Character.isDigit(pass.charAt(i))) {
                dig++;
            }
        }
        if (dig < 2) {
            return false;
        }
        return true;
    }

}