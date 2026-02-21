package Java;
class Person{
    String name;
    String gender;

    Person(String name, String gender){
        this.name=name;
        this.gender=gender;
    }

    void displayPersonDetails(){
        System.out.println("Name : " + name);
        System.out.println("Gender : " + gender);
    }
}

class Employee extends Person{


    int employeId;
    String department;

    Employee(String name, String gender,int employeId,String department){
        super(name, gender);
        this.employeId=employeId;
        this.department=department;
    
        
    }

    void displayemployeeDetails(){
         System.out.println("Employee Id : " + employeId);
         System.out.println("Department  : " + department);

    }
}

class Manager extends Employee{

    int Teamsize;

    Manager(String name, String gender,int employeId,String department,int Teamsize){
    super(name, gender, employeId, department);
    this.Teamsize=Teamsize;
}

    void displayMangerDetails(){

     System.out.println("Team Size : " + Teamsize);


    }

        
}
public class Multiinheri2 {

    public static void main(String[] args) {

        Manager m1=new Manager("shiva", "male", 1, "Business", 8);
        m1.displayPersonDetails();
        m1.displayemployeeDetails();
        m1. displayMangerDetails();
        
        
    }
    
}
