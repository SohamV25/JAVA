package SingletonClass;

class CofeeMachine{
    private int waterQty;
    private int cofeeQty;

    static private CofeeMachine my_machine = null;

    private CofeeMachine(){
        waterQty = 1;
        cofeeQty = 1;
    }

    static CofeeMachine getInstance(){
        if(my_machine == null){
            my_machine = new CofeeMachine();
        }
        return my_machine;
    }
}

public class Singleton {
    public static void main(String[] args) {
        CofeeMachine my_Machine = CofeeMachine.getInstance();
        CofeeMachine my_Machine2 = CofeeMachine.getInstance();
        CofeeMachine my_Machine3 = CofeeMachine.getInstance();

        if(my_Machine == my_Machine2 && my_Machine2 == my_Machine3){
            System.out.println("All are same");
        }

    }
}
