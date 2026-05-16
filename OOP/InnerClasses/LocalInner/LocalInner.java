package pkg;

class Outer{

    public void display(){

        class Inner{//This class is only inside the display method
            public void show(){
                System.out.println("Hello");
            }
        }

        System.out.println("show() without creating object");
        new Inner().show();

        System.out.println("show() with creating object");
        Inner obj = new Inner();
        obj.show();
    }
}

public class LocalInner {
    public static void main(String[] args) {
        Outer ou = new Outer();
        ou.display();
    }
}
