package Interface;

interface Icamera{// 'I' because if we want to make a class for camera then we can
    void click();
    void record();
}

interface ImusicPlayer{ // 'I' because if we want to make a class for music player then we can
    void play();
    void pause();
}

class Phone{
    public void call(){
        System.out.println("Phone is CALLING");
    }

    public void sms(){
        System.out.println("MESSEGING System");
    }
}

class Smartphone extends Phone implements Icamera, ImusicPlayer{
    public void click(){
        System.out.println("smartphone CLICKS PHOT");
    }

    public void record(){
        System.out.println("Smartphone RECORDS");
    }

    public void play(){
        System.out.println("plays MUSIC");
    }

    public void pause(){
        System.out.println("Pauses music");
    }

}

public class InterfaceExample {
    public static void main(String[] args) {
        Smartphone iphone = new Smartphone();

        iphone.call();
        iphone.sms();
        iphone.click();
        iphone.record();
        iphone.play();
        iphone.pause();
    }
}
