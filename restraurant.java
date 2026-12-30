import java.util.Scanner;
public class restraurant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.PIZZA");
        System.out.println("2.BURGER");
        System.out.println("3.PASTA");
        System.out.println("4.SANDWICH");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch(choice) {
            case 1 :
            System.out.println("Pizza - 249");
            break;
            case 2 :
            System.out.println("Burger - 199");
            break;
            case 3 :
            System.out.println("Pasta - 199");
            break;
            case 4 :
            System.out.println("Sandwich - 149");
            break;

        default :
        System.out.println("Invalid choice");
        } 
    }

    
}
