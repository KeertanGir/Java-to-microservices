package Encapculation;

public class Main {
    static void main() {

        Person p1 = new Person();
//        p1.name = "Keertan" // it is not accesable directly

//        You Have to use the methods

        p1.setName("Keertan Gir");
        p1.setAge(22);

        System.out.println(p1.getName());
        System.out.println(p1.getAge());


    }
}
