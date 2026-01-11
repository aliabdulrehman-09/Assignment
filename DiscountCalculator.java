import java.util.Scanner;

public class DiscountCalculator {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double dp;
        double op;
        double da;
        double dprice;

        while (true) {
            System.out.println("Please Enter Original Price:");

            op = sc.nextDouble();
            if (op >0) {
             break;   
            } else{
                System.out.println("Original Price Should be Greater than 0...");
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

        da = (dp * op)/100;
        dprice = op - da;

        System.out.println("Price after Discount is:"+dprice);

sc.close();

    }
    
}