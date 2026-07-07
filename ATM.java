import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        System.out.println("1. Balance:");
        System.out.println("2. Deposit:");
        System.out.println("3. Exit:");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch(choice) {
            case 1 :
            System.out.println("Balance is :" + balance);
            break;
            case 2 :
            System.out.println("Enter amount you want to depotsit:");
            int deposit = sc.nextInt();
            balance += deposit;
            System.out.println("Your updated balace is :" + balance);
            break;
            case 3 :
            System.out.println("Thank you");
            break;
        }

    }
    
}
