package Java;

public class Library {
    public static void main(String[] args) {
         
        int pileofbooks=40;
        int duebooks=12;
        int totalnotifications=0;

        for(int i=1;i<=duebooks;i++){

            System.out.println("Notification sent : " +i);
            totalnotifications++;

        }
        System.out.println("total Count : " +totalnotifications);
    }
}
