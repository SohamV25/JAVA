package StaticInnerClass;

class Outer{
    static int x = 10;
    int y = 20;

    static class Inner{
        public void show(){
            System.out.println("Static variable X : " + x);
            //we can only access static variable not others
        }
    }
}

public class Static {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner();//Here we dont have to use new twice as we had earlier as this class will be available everywehre 
        obj.show();
    }
}
