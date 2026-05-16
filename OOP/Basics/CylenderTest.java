package Basics;

class Cylender {
    double radi, height;

    public double lidArea(){
        return Math.PI * radi * radi;
    }

    public double surfaceArea(){
        return Math.PI * radi * height + (2 * Math.PI * radi * radi);
    }

    public double volume(){
        return Math.PI * radi * radi * height;
    }
    
}

public class CylenderTest {
    public static void main(String[] args) {
        Cylender cl = new Cylender();

        cl.height = 10;
        cl.radi = 10;
        System.out.println("Lid area: " + cl.lidArea());
        System.out.println("Surface Area: " + cl.surfaceArea());
        System.out.println("Volume: " + cl.volume());
    }
}
