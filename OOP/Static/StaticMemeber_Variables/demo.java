package StaticMemeber_Variables;

class HondaCity{
    static long price = 1000;
    int tax = 10;

    static public long getPrice(String state){ //can access only static members which is price
    switch (state) {
        case "mumbai":
            price = (long)(price + price * 0.10);
            return price;

        case "delhi":
            price = (long)(price + price * 0.01);
            return price;

        default:
            return price;
    }
    }
}


public class demo {
    public static void main(String[] args) {
        HondaCity car = new HondaCity();
        System.out.println(HondaCity.price);

        System.out.println("Price in mumbai: " + HondaCity.getPrice("mumbai"));
    }
}
