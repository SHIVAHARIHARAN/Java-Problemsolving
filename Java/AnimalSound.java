package Java;
class Animal{
    String name;
    String type;

    void makesound(){
        System.out.println("Animal making sound");
    }

}

class Dog extends Animal{

    void makesound(){
        System.out.println("Woof!");

    }
}
class Cat extends Animal{

    void makesound(){
        System.out.println("Meow!");
        
    }
}

public class AnimalSound{
    public static void main(String[] args) {

        Dog d1=new Dog();
        d1.name="cesar";
        d1.type="German Sheperd";
        d1.makesound();

        System.out.println();

        Cat c1=new Cat();
        c1.name="potter";
        c1.type="Persian";
        c1.makesound();



    }

}