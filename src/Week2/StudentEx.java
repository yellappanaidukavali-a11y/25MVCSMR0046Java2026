package Week2;

class Student{
    int id;
    String name;

    public Student(int id,String name) {
        this.id= id;
        this.name = name;

    }
}

public class StudentEx {
    public static void main(String[] args) {
        Student obj = new Student(9,"varsh");
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
