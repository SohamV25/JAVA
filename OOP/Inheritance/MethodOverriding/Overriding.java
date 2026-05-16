package MethodOverriding;

class Parent{
    void display(){
        System.out.println("This is parent class display method");
    }
}

class Child extends Parent{
    void display(){
        // super.display();
        System.out.println("This is child class Display method");
    }
}

public class Overriding {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();

        Parent sub = new Child(); // here we are making object of the child class only even it is in the field of parent class still the parent class method will be shadowed and child class method will overtake

        //Dynamic Mehtod Dispatch : here Parent sub -> here is sub is an 'reference' and called as Parent class reference like its a samll box named Parent who is pointing somewehre now, When a super class reference(parent class reference) is holding an object of Sub class (child class) and redefined method is called(display) then the method of object will be called so here we are making the object of child class hence the child class method will be called and the method of parent class will be shadowed
        sub.display();
    }
}
