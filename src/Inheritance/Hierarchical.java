package Inheritance;

class Animal{
    void hunt()
    {
        System.out.println("Animal Hunts for food");
    }
}
class Tiger extends Animal{
    void roar(){
        System.out.println("Tiger Roaring");
    }
}
class Cat extends Animal{
    void meow()
    {
        System.out.println("Cat meows");
    }
}
public class Hierarchical {
    public static void main(String[] args) {
        Cat ob=new Cat(); // first call
           ob.hunt();
           ob.meow();
        Tiger ob1=new Tiger();  // second call
          ob1.roar();
          ob1.hunt();

    }
}
