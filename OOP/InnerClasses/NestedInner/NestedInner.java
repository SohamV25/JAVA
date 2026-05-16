package NestedInnerPkg;

class Outer{
    int x = 10;

    class Inner{
        int y = 20;

        public void InnerDisplay(){
            System.out.println(x + " " + y);//inner class can acces x without creating object
        }
    }

    public void OuterDisplay(){
        Inner obj = new Inner(); //To access the y and the method we have. to create the object 
        System.out.println("Calling inner display method");
        obj.InnerDisplay();
        System.out.println("Accessing 'y' variable using objcet = obj.y"  + obj.y);
        System.out.println("_______________________________________________");
    }
}

public class NestedInner {
    public static void main(String[] args) {
        Outer ou = new Outer();
        ou.OuterDisplay();

        //To create object of inner class first we have to create the object of outer class
        Outer.Inner oi = new Outer().new Inner();
        System.out.println("Used: Outer.Inner oi = new Outer().new Inner();");
        oi.InnerDisplay();
    }
}
