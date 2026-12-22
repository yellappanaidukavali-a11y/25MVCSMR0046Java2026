package Week5;
class NaiduDad{
    void laddu(){
        System.out.println("TejaDad won");
    }
}
class Naidu extends NaiduDad{
    void laddu(){
        System.out.println("Naidu won");
    }
    void chain(){
        System.out.println("gold chain");
    }
}
public class RuntimeEx{
    public static void main(String[] args) {
        NaiduDad obj1=new NaiduDad();
        Naidu obj2=new Naidu();
        NaiduDad obj=new Naidu();
        obj2.chain();
    }
}
/*
TejaDad obj=new Teja();
refernce         actual object
 */




