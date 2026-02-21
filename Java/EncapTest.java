package Java;

class Employee{

    private int empId;
    private String name;
   private double salary;


public void setId(int empId){
    this.empId=empId;

}

public int getId(){
    return empId;
}

public void setName(String name){
    this.name=name
    ;
}

public String getName(){
    return name;
}

public void setSalary(double salary){
    this.salary=salary;
}

public double getSalary(){
    return salary;
}
}
public class EncapTest {

    public static void main(String[] args) {

        Employee e1=new Employee();
        e1.setId(01);
        e1.setName("ram");
        e1.setSalary(2000.0);

        System.out.println("Employee Details :");
        System.out.println("Id : " +e1.getId());
        System.out.println("Name : " +e1.getName());
        System.out.println("Salary : " +e1.getSalary());

    }


    
}

