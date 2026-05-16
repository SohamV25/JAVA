package loop;
import java.util.*;

public class SwitchCase {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("The day is monday");
                break;
            case 2:
                System.out.println("The day is tuesday");
                break;
            case 3:
                System.out.println("The day is wednesday");
            default:
                System.out.println("Invalid choice");
                break;
        }
    }
}
