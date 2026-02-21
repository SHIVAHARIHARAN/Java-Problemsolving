package Java;

class BankAccount{
    private int accountNumber;
    private String accountHolder;
    private double balance;


    void setAccountDetails(int accountNumber,String accountHolder ,double balance){

        this.accountNumber=accountNumber;
        this.accountHolder=accountHolder;
        this.balance=balance;
    }

    void deposit(double amount){
        balance+=amount;
        System.out.println("Deposited amount : " +amount + " to " +accountHolder);
    }

    void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Withdrawed amount : " +amount+ " from " +accountHolder);
        }else{
            System.out.println("Insufficient Balance");
        }
    }

    public double getbalance(){

        return balance;

    }

    void displayAccountInfo(){
        
    System.out.println("Account number : " +accountNumber);
    System.out.println("Holder Name : " +accountHolder);
    System.out.println("Account Balance : " +getbalance());

    }

    void transfer(BankAccount targetaccount , double amount){

        if(balance>=amount){
        this.balance-=amount;
        targetaccount.balance+=amount;
        System.out.println("Transferred " + amount + " from " + accountHolder + " to " + targetaccount.accountHolder);
    } else {
        System.out.println("Insufficient balance for transfer");
    }
}
            
            
    }

public class BankAcc {

    public static void main(String[] args) {
        
        BankAccount acc1=new BankAccount();
        acc1.setAccountDetails(1,"shiva",1000);
        acc1.deposit(2000);
        acc1.withdraw(200);
        acc1.displayAccountInfo();


        System.out.println();

        BankAccount acc2=new BankAccount();
        acc2.setAccountDetails(2,"Rithi",2000);
        acc2.deposit(1000);
        acc2.withdraw(200);
        acc2.displayAccountInfo();

        System.out.println();



        acc1.transfer(acc2,200);
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
    }
    
}
