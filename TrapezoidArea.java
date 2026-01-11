import java.util.Scanner;

public class TrapezoidArea {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double k;
        double h;
        double a;
        double b;

        while (true) {
            System.out.println("Enter the length of the first parallel side 'a':");

            a = sc.nextDouble();
            if (a >0) {
             break;   
            } else{
                System.out.println("Length Should be Greater than 0...");
            }

        }

        while (true) {
            System.out.println("Enter the length of the second parallel side 'b':");

            b = sc.nextDouble();
            if (b >0) {
             break;   
            } else{
                System.out.println("Length Should be Greater than 0...");
            }

        }

        while (true) {
            System.out.println("Enter the perpendicular distance 'height' between the parallel sides 'h':");

            h = sc.nextDouble();
            if (h >0) {
             break;   
            } else{
                System.out.println("height Should be Greater than 0...");
            }

        }

        k = h * (a + b)/2;

        System.out.println("Area of the trapezoid is:"+k);

sc.close();

    }
    
}