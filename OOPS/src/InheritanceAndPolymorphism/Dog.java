package InheritanceAndPolymorphism;

//Inheritence
class Dog extends Animal{

//    Polymorphism
    @Override
    public void eat(){
        System.out.println("Dog eat Bones!");
    }

    public void bark(){
        System.out.println("Dog barks!");
    }

}
