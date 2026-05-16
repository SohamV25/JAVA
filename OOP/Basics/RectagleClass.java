class Rectangle{
    int length;
    int breadth;

    public int perimeter(){
        return 2 * (length + breadth);
    }

    public int area(){
        return length * breadth;
    }

    public boolean isSquare(){
        if(length == breadth){
            return true;
        }else{
            return false;
        }
    }
}

class RectangleClass{
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.length = 10;
        rect.breadth = 5;

        System.out.printf("Perimeter: %d", rect.perimeter());
        System.out.printf("Area: %d", rect.area());
        System.out.println("Is Square: "+ rect.isSquare());

    }
}