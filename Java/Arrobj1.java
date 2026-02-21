package Java;

class Book{
    String title;
    String author;
    int price;

}

public class Arrobj1 {
    
    public static void main(String[] args) {
        
        Book b1=new Book();
        b1.title="Wof";
        b1.author="Apj";
        b1.price=200;

        Book b2=new Book();
        b2.title="last";
        b2.author="shiva";
        b2.price=200;


        Book b3=new Book();
        b3.title="next";
        b3.author="rithi";
        b3.price=200;


        Book b4=new Book();
        b4.title="best";
        b4.author="ram";
        b4.price=200;


        Book b5=new Book();
        b5.title="what";
        b5.author="charan";
        b5.price=200;

        



        Book Book[]=new Book[5];
        Book[0]=b1;
        Book[1]=b2;
        Book[2]=b3;
        Book[3]=b4;
        Book[4]=b5;

        for(int i=0;i<Book.length;i++){
            System.out.println(Book[i].title + " Written by " + Book[i].author + " and its price is " + Book[i].price);
        }


    }
}
