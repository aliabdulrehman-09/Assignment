import java.util.Scanner;

public class Circle {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double a;
        double c;
        double r;

        while (true) {
            System.out.println("Please Enter The Value of Radius 'r':");

            r = sc.nextDouble();
            if (r != 0) {
             break;   
            } else{
                System.out.println("The Value of Radius 'r' Should not be 0...");
            }

        }

        c = 2 * Math.PI * r;

        a = Math.PI * r * r;

        System.out.println("Circumference of the Circle is:"+c);
        System.out.println("and");
        System.out.println("Area of the Circle is:"+a);

sc.close();

    }
    
}