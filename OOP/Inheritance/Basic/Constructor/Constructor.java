package Inheritance.Basic.Constructor;

class GrandParent{
    public GrandParent(){
        System.out.println("This is grand parent");
    }
}

class Parent extends GrandParent{
    public Parent(){
        System.out.println("This is parent");
    }
}

class Child extends Parent{
    public Child(){
        System.out.println("This is child");
    }
}

public class Constructor {
    public static void main(String[] args) {
        
    
    Child obj = new Child();
    }
}
