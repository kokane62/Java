import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username = "admin";
        String password = "Nayan@123";

        System.out.println("Enter Username:");
        String user = sc.nextLine();

        System.out.println("Enter Password:");
        String pass = sc.nextLine();

        if (user.equals(username)) {
            if (pass.equals(password)) {
                System.out.println("Successful Login");
            } else {
                System.out.println("Invalid Password");
            }
        } 
        else {
            System.out.println("Invalid Credentials");
        }

        sc.close();
    }
}