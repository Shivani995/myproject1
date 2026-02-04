package solid.lsp.incorrect;

public class LightBuld {
    void turnOn(){
        System.out.println("Light buld turned on");
    }
    void turnOff(){
        System.out.println("Light buld is turned off");
    }
}
class NightBuld {
    void turnOn(){
        System.out.println("Night buld turned on");
    }
    void turnOff(){
        System.out.println("Night buld is turned off");
    }
}
class Switch{
    LightBuld lightBuld;
    public Switch(LightBuld lightBuld){
        this.lightBuld=lightBuld;
    }
    public void operate(){
        lightBuld.turnOn();
    }
    //create nightbuld also -->what is the problem with this.
}
class Main{
    public static void main(String[] args) {
        LightBuld lightBuld=new LightBuld();
        Switch aswitch=new Switch(lightBuld);
        aswitch.operate();
    }
}