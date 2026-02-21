package Java;
public class Elevator{

  
    public static void main(String[] args) {

        result();
       
    }
    public static void result(){

         
        int limit = 640;
        int boxweight = 40;
        int weightadded =0;
        int count=0;

        for(int i=1;i<=limit/boxweight;i++){

            weightadded+=40;
            count++;
        }

        System.out.println("So " + count + "boxex can be Added For limit" + weightadded);
        
    }

}