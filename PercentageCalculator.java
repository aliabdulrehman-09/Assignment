import java.util.Scanner;

public class PercentageCalculator {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double mm;
        double om;
        double p;

        while (true) {
            System.out.println("Please Enter Your Maximum Marks:");

            mm = sc.nextDouble();
            if (mm >0) {
             break;   
            } else{
                System.out.println("Maximum Marks Should be Greater than 0...");
            }

        }

        while (true) {
            System.out.println("Please Enter Your Obtained Marks");

            om = sc.nextDouble();
            if (om >=0) {
             break;   
            } else{
                System.out.println("Please Enter Valid Obtained Marks:");
            }

        }

        p = om / mm * 100;

        System.out.println("Your Percentage is:"+p);

sc.close();

    }
    
}