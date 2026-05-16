package loop;

public class Fibonacci {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        System.out.print(first + " " + second + " ");
        for(int i = 0 ; i < 5 ; i++){
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third; 
        }
    }
}
