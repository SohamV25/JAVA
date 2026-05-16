package pkg;
import java.util.*;

public class SumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();

        int []arr = new int[size];

        for(int i = 0 ; i < arr.length ; i++){
            System.out.print("Enter element at index " + i + ": ");
            int elem = sc.nextInt();
            arr[i]=elem;
            System.out.println();
        }

        System.out.print("The array you entered is: ");
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.print("Sum of the array elements will be: ");
        int sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        System.out.print(sum);

        //SearchElem
        System.out.print("\nEnter the element you want to search: ");
        int searchElem = sc.nextInt();


        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == searchElem){
                System.out.printf("\nElement %d found at %d\n",searchElem, i);
                break;
            }
        }

        //Max elem
        //Second Largest element
        int max = arr[0];
        int max1=arr[0];
        int max2=arr[0];
        int secondLargest = arr[0];
        
        for(int i = 0 ; i < arr.length ; i++ ){
            if(arr[i] > max){
                max = arr[i];
            
        }
    }
        System.out.println("Largest element from the array is : " + max);

        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] > max1){
                max2=max1;
                max1=arr[i]; 
            }
            else if(arr[i] > max2 && arr[i]!=max1){
                max2=arr[i];
            }
        }
   
        System.out.println("Second Largest element from the array is : " + max2);
        
        
    }
}
