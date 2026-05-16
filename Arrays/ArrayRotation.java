package pkg;

public class ArrayRotation {
        public static void main(String[] args) {
            int arr[] = {1,2,3,4,5,6,7,8,9};
            
            int temp = arr[0];

            for(int x:arr){
                System.out.print(x+",");
            }

            for(int i = 0 ; i < arr.length - 1 ; i++){
                arr[i] = arr[i+1];
            }

            arr[arr.length - 1] = temp;
            System.out.println();
            for(int x:arr){
                System.out.print(x+",");
            }
        }
}
