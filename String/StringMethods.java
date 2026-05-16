package String;

public class StringMethods {
    //All of these are methods so they will apply on object so obj.method()
    public static void main(String[] args) {
        String str1 = "JAVA";

        System.out.println("Length using str1.length(): " + str1.length());
        
        String str2 = str1.toLowerCase();//Gives a new string
        System.out.println("str1.toLowerCase : " + str2);

        String str3 = str1.toUpperCase();//Gives a new string gives uppercase all
        System.out.println("str1.toUpperCase : " + str3);

        String str4 = "    Java.   ";
        String str5 = str4.trim();
        System.out.println("str4.trim() : " + str5);

        //substring str.substring(int beginning (<- this is index)), str.substring(Beginning, end <- this will not be counted hence, ending - 1)
        String str6 = "Welcome";
        String str7 = str6.substring(3);
        System.out.println("str6.substring() : " + str7);

        String str8 = str6.substring(3, 7);
        System.out.println("str6.substring(4,7)" + str8);

        //replace -> every old charecter with new charecter each charecter will be replaced
        String str9 = "gagan";
        String str10 = str9.replace("g", "n");
        System.out.println("str9.replace('g', 'n') " + str10);


        String str11 = "www.google.com";
        if(str11.startsWith("www")){  //<- This will return a boolean 
            System.out.println("The string is a website");
        }if(str11.endsWith(".com")){
            System.out.println("It is a commertial website");
        }


    }
}
