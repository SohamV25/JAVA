package AnonymousClass;

abstract class My{
    abstract public void show();
}

class Outer{

    public void display(){
        My obj = new My(){
            public void show(){
                System.out.println("Hello, from Anonymous class");
            }
        };//Here in java we cannot create object of abstract class or interface still we are creating object now this is local but we are defining the object without creating class also ';' this is used after defining the class

        //Also works for interface
        obj.show();
    }

}

public class Anynymoust {
    public static void main(String[] args) {
        Outer ou = new Outer();
        ou.display();
    }
}
