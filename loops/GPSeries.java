package loop;
import java.util.*;

public class GPSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the ratio: ");
        int ratio = sc.nextInt();

        int num = 1;
        for(int i = 0 ; i < 10 ; i++){
            System.out.print(num + " ");
            num *= ratio;
        }
    }
}
