package labprograms.StackHeapDemo02;
class Employee{
    int id;
    String name;
    double salary;



    Employee(int id, String name, double salary){
        this.id = id;
        this.name=name;
        this.salary=salary;



    }
    void display(){
        System.out.println("ID:" + id);
        System.out.println("Nmae:" +name);
        System.out.println("Salary:" + salary) ;

    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1=new Employee(1,"sai",40000);
        Employee e2= new Employee(2,"harry",90000);
        Employee e3= new Employee(3,"naidu",80000);

        e1.display();
        e2.display();
        e3.display();
    }
}
