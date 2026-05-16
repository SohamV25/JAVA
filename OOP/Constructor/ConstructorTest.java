package Constructor;

class Rectangle{
    double length, breadth;

    public Rectangle(){
        this.length = 1;
        this.breadth = 1;
        displayDetails();
    }

    public Rectangle(double length, double breadth){
        this.length = length;
        this.breadth = breadth;
        displayDetails();
    }

    public Rectangle(double side){
        this.length = this.breadth = side;
        displayDetails();
    }
    
    public void displayDetails(){
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());

    }

    public double area(){
        return length * breadth;
    }

    public double perimeter(){
        return 2 * (length + breadth);
    }
}

public class ConstructorTest {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle();
        System.out.println();

        Rectangle rect2 = new Rectangle(10,5);
        System.out.println();

        Rectangle rect3 = new Rectangle(10);
    }
}
