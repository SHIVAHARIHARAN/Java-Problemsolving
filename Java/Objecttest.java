package Java;
 
class Book{

    String title;
    String Author;
    Double price;

    public void displayBookInfo(){

        System.out.println("Title  : " + this.title);
        System.out.println("Author : " + this.Author);
        System.out.println("Price  : " + this.price);

       

    }

}
public class Objecttest{

    public static void main(String[] args) {
        
        Book bk1=new Book();
        
        bk1.title="The Alchemist";
        bk1.Author="Paulo Coelho";
        bk1.price=399.0;

        Book bk2=new Book();

        bk2.title="Atomic Habits";
        bk2.Author="James Clear";
        bk2.price=499.0;

        System.out.println("Book 1 : ");
        bk1.displayBookInfo();
        System.out.println("Book 2 : ");
        bk2.displayBookInfo();


    }

}