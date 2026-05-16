package MethodOverriding;

class TV{

    public void turnOn(){
        System.out.println("Old TV Turn ON");
    }

    public void changeChannel(){
        System.out.println("Old TV Change channel");
    }
}

class SmartTV extends TV{
    @Override
    public void turnOn(){
        System.out.println("Smart TV Turns ON");
    }

    @Override
    public void changeChannel(){
        System.out.println("Smart TV Changes channel");
    }

    public void browse(){
        System.out.println("Smart TV is browsing internet");
    }
}


public class DynamicMethodDispatch {
    public static void main(String[] args) {
        TV tvObj = new SmartTV();
        tvObj.turnOn();
        tvObj.changeChannel();
        // tvObj.browse();// the reference is of 'TV' so it will have only the parent class method even tho it is holding a child class object the 'browse' method is in child class but not in parent class so the reference will not show this method but can show turn on and switch channels

    }
}
