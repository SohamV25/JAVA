package SingletonClass;

class CofeeMachine{
    private int waterQty;
    private int cofeeQty;

    static int counter = 0;
    static CofeeMachine my = null;

    private CofeeMachine(){
        waterQty = 1;
        cofeeQty = 1;
    }

    static CofeeMachine getInstance(){
        if(counter <= 3){
            my = new CofeeMachine();
        }
        counter += 1;
        return my;
    }
}

public class MultipleObj {
    public static void main(String[] args) {
        CofeeMachine obj1 = CofeeMachine.getInstance();
        CofeeMachine obj2 = CofeeMachine.getInstance();
        CofeeMachine obj3 = CofeeMachine.getInstance();
        CofeeMachine obj4 = CofeeMachine.getInstance();

        if(obj1 == obj2 && obj2 == obj3 && obj3 == obj4){
            System.out.println("all are same");
        }

        System.out.println(obj1 + " " + obj2 + " " + obj3 + " " + obj4);
    }
}
