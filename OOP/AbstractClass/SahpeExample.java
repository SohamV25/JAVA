package AbstractClass;

abstract class Shape {
    abstract double area();
    abstract double perimeter();
}

class Circle extends Shape{
    private double radius;
    Circle(double radius){
        this.radius = radius;
    }

    public double area(){
        return Math.PI * radius * radius;
    }

    public double perimeter(){
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape{
    private double length, breadth;

    Rectangle(double length, double breadth){
        this.length = length;
        this.breadth = breadth;
    }

    public double area(){
        return length * breadth;
    }

    public double perimeter(){
        return 2 * (length + breadth);
    }
}


public class SahpeExample {
    public static void main(String[] args) {
        Shape circle = new Circle(10.00);
        Shape rectangle = new Rectangle(5, 10);

        System.out.println("The area of circle is: "+circle.area());
        System.out.println("The Perimeter of the circle is: " + circle.perimeter());

        System.out.println("The area of rectangle: " + rectangle.area());
        System.out.println("Perimeter of rectnagle: " + rectangle.perimeter());
    }
}
