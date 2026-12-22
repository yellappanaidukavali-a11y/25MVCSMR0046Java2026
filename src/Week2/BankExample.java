package Week2;

class  Bank{
    int amount;

    void deposit(int a){
        this.amount =a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(){

        System.out.println();
    }
}

public class BankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();

        obj.deposit(500);
        obj.checkbalance();
        obj.withdraw();
    }
}
