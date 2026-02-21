package Java;

class Person{
    String name;
    int age;
     

    Person(String name,int age){

        this.name=name;
        this.age=age;

    }

    void displaypersoninfo(){

        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);

    }

}

class Teacher extends Person{

    String subject;
    
    Teacher(String name,int age, String subject){

        super(name, age);
        this.subject=subject;

    }

    void displayteacherinfo(){

        System.out.println("Subject : " + subject);
    }
}

class Classteacher extends Teacher{

    int classgrade;

    Classteacher(String name,int age, String subject,int classgrade){



        super(name, age, subject);
        this.classgrade=classgrade;
        
    }

    void displayClassTeacherInfo(){

        System.out.println("Class Grade : " + classgrade);

    }

}

public class Multiinheri {

    public static void main(String[] args) {
        

        Classteacher c1=new Classteacher(null, 0, null, 0);

        c1.name="shiva";
        c1.age=20;
        c1.subject="Maths";
        c1.classgrade=12;

      
        c1.displaypersoninfo();
        c1.displayteacherinfo();
          c1.displayClassTeacherInfo();

        
    }
    
}
