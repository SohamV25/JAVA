package pkg;
import java.util.*;

public class InsertElem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = {1,2,3,4,5,6,0,0,0,0};
        System.out.print("Enter index at which you want to insert: ");
        int index = sc.nextInt();

        System.out.print("Enter the element: ");
        int elem = sc.nextInt();

        System.out.print("\nBefore inserting:\n");
        for(int x : arr){
            System.out.print(x + ",");
        }

        for(int i = arr.length - 1 ; i > index; i--){
            arr[i] = arr[i - 1];
        }

        arr[index] = elem;
        System.out.print("\nafter inserting:\n");
        for(int x : arr){
            System.out.print(x + ",");
        }

    }
}
