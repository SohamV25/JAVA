package Inheritance;

class Circle{
    protected double radius;
    
    public Circle(){
        
    }

    public Circle(double radius){
        this.radius = radius;
    }

    public double area(){
        return 3.14 * radius * radius;
    }

    public double perimeter(){
        return Math.PI * 2 * radius;
    }
}


class Cylinder extends Circle{
    
    public double height;
    public Cylinder(double radius, double height){
        super(radius);
        this.height = height;
    }
    

    public double volume(){
        return area() * height;
    }
}

public class Inherit{
    public static void main(String[] args){
        Cylinder obj = new Cylinder();

        obj.radius = 10.00;
        obj.height = 10.00;
        System.out.println(obj.volume());
    }
}