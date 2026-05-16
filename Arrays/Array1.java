package pkg;

public class Array1 {
    public static void main(String[] args) {
        int A[] = new int[5];
        int B[] = {1,2,3,4,5};
        System.out.println(A.length);
        System.out.println(B.length);

        for(int i = 0 ; i < 5 ; i++){
            System.out.print(A[i] + "  ");
        }
        
        System.out.println();
        
        for(int x : B){
            System.out.print(x + "  ");
        }
    }
}
