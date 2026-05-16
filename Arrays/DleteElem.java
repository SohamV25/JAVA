package pkg;
import java.util.*;

public class DleteElem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = {1,2,3,4,5,6,0,0,0,0};
        System.out.print("Enter index you want to delete ");
        int index = sc.nextInt();

        

        System.out.print("\nBefore deleting\n");
        for(int x : arr){
            System.out.print(x + ",");
        }

        int temp = arr[index];

        for(int i = index ; i < arr.length - 1 ; i++){
            arr[i] = arr[i + 1];
        }

        System.out.println("After deleting");
        for(int x : arr){
            System.out.print(x + ",");
        }
    }
}
