package Interface;

interface Interface{
    void method1();
    void method2();
}

class Sub implements Interface{
    public void method1(){
        System.out.println("METHOD 1");
    }

    public void method2(){
        System.out.println("This is method 2");
    }

    public void method3(){
        System.out.println("This is method 3");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Interface base_obj = new Sub();

        base_obj.method1();
        base_obj.method2();
        // base_obj.method3();
    }
}
