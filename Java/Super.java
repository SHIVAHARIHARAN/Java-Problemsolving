package Java;


class Vehicle{
    String brand = "Generic Brand";
    void start(){
        System.out.println("Vehicle is starting");
    }


}

class Car extends Vehicle{
    String brand ="Toyota";

    void showbrands(){

        System.out.println("child Brand : " + brand);
        System.out.println("parent Brand : " +super.brand);
       
    }
    void start(){
        super.start();
    }
}

public class Super {

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.showbrands();
        c1.start();
    }
    
}
