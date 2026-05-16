package loop;
import java.util.*;

public class APSeries {
    public static void main(String[] args) {
        int update;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the difference you want: ");
        int diff = sc.nextInt();

        System.out.print("Enter the length of series: ");
        int length = sc.nextInt();

        System.out.print("Enter the first number: ");
        int initiation = sc.nextInt();
        for(int i = 0 ; i <=length ; i++){
            System.out.print(initiation + " ");
            initiation += diff;
        }
    }
}
