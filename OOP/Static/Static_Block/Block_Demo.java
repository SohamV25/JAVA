package Static.Static_Block;

class Test{ //As this class will not load automatically
    //It will load only when the class is called hence we have to create the object
    static{
        System.out.println("This is STATIC BLOCK 2");
    }
    static{
        System.out.println("This is STATIC BLOCK 2");
    }
}

public class Block_Demo {
    // static{
    //     System.out.println("This is STATIC BLOCK 1");
    // } // *** These are loaded first when class is loaded ***
    
    public static void main(String[] args) {
        System.out.println("This is Main Block");
        Test test_obj = new Test();
    }

    // static{
    //     System.out.println("This is STATIC BLOCK 2");
    // }
}
