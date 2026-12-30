import java.util.Scanner; 
public class vote {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your age:");
        int n = sc.nextInt();
        if (n >= 18 ) {
            System.err.println("You are eligible");
        }
        else {
            System.out.print("you are not elibile");
        }


    }
    
}
