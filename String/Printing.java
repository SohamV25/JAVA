package String;

public class Printing {
    public static void main(String[] args){
        System.out.println("Sum " + 10 + 20);

        //Formated Output
        System.out.printf("Hello\n");
        int x = 5;
        float y = 12.245f;
        char z = 'a';
        String str = "Java Programming";
        System.out.printf("Integer : %d, Float : %f, Charecter : %c\n", x, y, z);

        //Indexed specified
        System.out.printf("%2$f, %1$d, %3$s\n", x, y, str);

        //width
        System.out.printf("%5d\n",x);
        System.out.printf("%05d\n",x);

        //floating point
        float c = 123.3124f;
        System.out.printf("%.2f\n", c);


        //String
        //String is array of charecter
        char s[] = {'s','o', 'h', 'a', 'm'};
        String str2 = new String(s);
        System.out.println(str2);

        String str3 = "Soham";//This will be created in pool
        String str4 = "Soham";// ^ This will point to the same object
        str4 = str4 + "Vaidya";
        System.out.println(str4);
        String str5 = new String("Soham"); //This will be created in heap

        //String methods
        String 

    }
}
