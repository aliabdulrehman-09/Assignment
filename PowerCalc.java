import java.util.Scanner;

public class PowerCalc {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double P;
        double V;
        double I;

            System.out.println("Please Enter the Value of Voltage in volts 'V':");

            V = sc.nextDouble();

            System.out.println("Please Enter the Value of Current in ampere 'I':");

            I = sc.nextDouble();


        P = V * I;

        System.out.println("Power in watts 'P' equals to:"+P);

sc.close();

    }
    
}