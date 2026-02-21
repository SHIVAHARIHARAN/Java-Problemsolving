package Java;

abstract class Vehicle{
    abstract void start();

    void fuel(){
        System.out.println("Vehicle needs fuel ");
    }
}

class Car extends Vehicle{

    System.out.println("Car is starting");
}
public class Abstract {

    public static void main(String[] args) {
        
    }
    
}
