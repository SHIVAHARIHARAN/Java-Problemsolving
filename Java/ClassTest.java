package Java;

class BankAccount{

    int accountNumber;
    String holderName;
    double balance;

    void deposit(double amount){

        balance+=amount;
            System.out.println("deposited of " + holderName + ": " + amount);

       
        

    }
    void  withdraw(double amount){

        if(balance>=amount){
            balance-=amount;
            System.out.println("withdraw of " + holderName + ": " + amount);

        }
        else{
           System.out.println("insufficient balance");

        }

    }

     void displaybalance(){

         System.out.println(holderName + "'s Balance: " + balance);

    }
    


}

public class ClassTest {

    public static void main(String[] args) {


        BankAccount b1=new BankAccount();
        b1.accountNumber=01;
        b1.holderName="shiva";
        b1.balance=100.0;

         BankAccount b2=new BankAccount();

        b2.accountNumber=02;
        b2.holderName="Ram";
        b2.balance=100.0;


        b1.deposit(1000);
        b1.withdraw(100);
        b1.displaybalance();


        System.out.println();

        b2.deposit(100);
        b2.withdraw(20);
        b2.displaybalance();



       
    }

    
}
