package loop;


public class DisplayNumber {
     static String giveNum(char str){
        switch (str) {
            case '0':
                return "Zero";
                
            case '1':
                return "One";

            case '2':
                return "Two";

            case '3':
                return "Three";

            case '4':
                return "Four";

            case '5':
                return "Five";

            case '6':
                return "Six";
            
            case '7':
                return "Seven";

            case '8':
                return "Eight";

            case '9':
                return "Nine";


        
            default:

                break;
        }
        return "";
    }
    public static void main(String[] args) {
        int num = 1700;
        String str = "";

        while(num > 0){
            int rem = num % 10;
            num = num / 10;
            str = str + rem;
        }
        

        for (int i = str.length() - 1 ; i >= 0 ; i--){
            System.out.print(giveNum(str.charAt(i)) + ' ');
        }
    }
}
