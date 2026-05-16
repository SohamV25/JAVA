package DataHiding;


class Rectangle{
   private int length, breadth;

    public void setLenBreadth(int len, int breadth){
        if(len < 0){
            this.length = 0; // this is the main use of data hiding
            System.out.println("Length was set to 0");
            return;
        }
        if(breadth < 0){
            this.breadth = 0;
            System.out.println("Breadth was set to 0");
            return;
        }
        this.length = len;
        this.breadth = breadth;
    }

    public void getDetails(){
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }

    public int area(){
        return length * breadth;
    }

    public int perimeter(){
        return 2 * (length + breadth);
    }
}

public class GettersAndSetters {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle();

        rect1.setLenBreadth(10, 5);
        rect1.getDetails();
        System.out.println();

        Rectangle rect2 = new Rectangle();

        rect1.setLenBreadth(0, 5);
        rect2.getDetails();
        System.out.println();

        Rectangle rect3 = new Rectangle();

        rect3.setLenBreadth(10, 0);
        rect3.getDetails();

    }
}
