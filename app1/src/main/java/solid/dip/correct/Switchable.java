package solid.dip.correct;
interface Switchable {
    void turnOn();
    void turnOff();
}
class Switch{
    Switchable switchable;
    public Switch(Switchable switchable){
        this.switchable=switchable;
    }
    public void operate1(){
        switchable.turnOn();
    }
    public void operate2(){
        switchable.turnOff();
    }
}
class LightBulb implements Switchable{
    @Override
    public void turnOn() {
        System.out.println("LightBuld Turned On");
    }
    @Override
    public void turnOff(){
        System.out.println("LightBuld Turned Off");
    }
}
class NightBulb implements Switchable{
    @Override
    public void turnOn() {
        System.out.println("NightBuld Turned On");
    }
    @Override
    public void turnOff(){
        System.out.println("NightBuld Turned Off");
    }
}
class Main{
    public static void main(String[] args) {
        LightBulb lightBulb = new LightBulb();
        NightBulb nightBulb = new NightBulb();
        Switch aswitch=new Switch(lightBulb);
        aswitch.operate1();
        aswitch.operate2();
        Switch aswitch1=new Switch(nightBulb);
        aswitch1.operate1();
        aswitch1.operate2();

    }
}
