import mypack1.Demo1 ;
import mypack1.Demo2 ;

class Test{
    protected int x = 10;
}


public class Main{

    public static void main(String[] args){
        Demo1 d1 = new Demo1();
        Demo2 d2 = new Demo2();
    

        d1.display();
        d2.display();

        Test obj = new Test();
        System.out.println(obj.x);
        
    }

}