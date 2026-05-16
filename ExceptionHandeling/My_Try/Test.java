public class Test {
    public static void main(String[] args) {
        System.out.println("Started the code");
        int a, b, c;
        try{
            a = 5;
            b = 0;
            c = a/b;

            System.out.println("Result of a / b: " + c);
        }catch(ArithmeticException obj){
            System.out.println("Division by 0 not allowded " + obj);
        }
        
        System.out.println("End of program");
        System.out.println("Bye");
    }
}
