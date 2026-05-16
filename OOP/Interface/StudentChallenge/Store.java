package StudentChallenge;

interface member{
    void callBack();
}

class Customer implements member{
    public String name;
    Customer(String name){
        this.name = name;
    }

    @Override
    public void callBack(){
        System.out.println(name + "I got the message");
    }
}

public class Store {
    public member members[] = new member[10]; 
    int counter =0;
    public void register(member obj){
        members[counter++] = obj;
    }

    public void inviteSale(){
        for(int i = 0 ; i < members.length ; i++){
            members[i].callBack();
        }
    }

    public static void main(String[] args) {

        Store store = new Store();

        for(int i = 0 ; i < 10 ; i++){
            Customer cust = new Customer(i + " Customer");
            store.register(cust);
        }

        store.inviteSale();


    }
}
