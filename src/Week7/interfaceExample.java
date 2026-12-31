package Week7;
/*
concrete - full implemention
abstract - no implemention
 */
interface Flyable {
    void fly();
    default void eat(){
        System.out.println("i know how to eat");
    }
}
class Robo implements Flyable{
    @Override
    public void fly(){
        System.out.println("Robo can fly");
    }
}
class pakshiRaja implements Flyable{
    @Override
    public void fly() {
        System.out.println("pakshiRaja can fly");
    }
}
public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj1= new Robo();
        Flyable obj2= new pakshiRaja();
        obj1.fly();
        obj2.fly();

    }
}
