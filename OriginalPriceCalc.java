import java.util.Scanner;

public class OriginalPriceCalc {
  
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double dp;         
        double op;         
        double da;         
        double dprice;

        while (true) {
            System.out.println("Please Enter Discounted Price:");
 
            dprice = sc.nextDouble();
            if (dprice >0) {
                break;
            } else{
                System.out.println("Discounted Price Should be Greater than 0...");
            }
        } 
        
        while (true) {
            System.out.println("Please Enter Discount Percentage:");
            dp = sc.nextDouble();
            if ((dp >0) && (dp <=100)) {
                break;
            } else{
                System.out.println("Discount Percentage Should be in between 1-100:");
            }   
        }  

        da = (dp * dprice)/(100-dp); 
        op = dprice + da;    
        System.out.println("Price Before Discount Was:"+op);  
        
sc.close();  

    }    

}