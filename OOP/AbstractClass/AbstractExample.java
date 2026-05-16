package AbstractClass;

abstract class Super{
    public Super(){
        System.out.println("This is the constructor of SUPER class");
    }

    public void method1(){
        System.out.println("METHOD 1 SUPER class");
    }

    abstract public void method2();
}

class Sub extends Super{
    public void method2(){
        System.out.println("This is inherited from abstract class to make a CONCRETE CLASS");
    }
}

public class AbstractExample {
    public static void main(String[] args) {
        Super sub_obj = new Sub();
        sub_obj.method1();
        sub_obj.method2();
    }
}
