package InheritanceAndPolymorphism;

public class main {

    public static void main(String[] args){
        Dog dog = new Dog();

        dog.name = "Tommy";
        dog.bark();
        dog.eat();


        Animal myAnimal = new Dog();
        myAnimal.name = "Tom";
        myAnimal.eat();  // --> but the Out og this Eat method was   dogs Class because Java decide to use Dog method here
//        This is called Dynamic Method Dispatching / UpCasting

//        myAnimal.bark(); ---> is not available because the Reference of Animal class




    }

}
