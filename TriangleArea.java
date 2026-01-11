import java.util.Scanner;

public class TriangleArea {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double s;
        double a;
        double b;
        double c;
        double result;
        double area;

        while (true) {
            System.out.println("Enter the length of the first side of a Triangle 'a':");

            a = sc.nextDouble();
            if (a >0) {
             break;   
            } else{
                System.out.println("Length Should be Greater than 0...");
            }

        }

        while (true) {
            System.out.println("Enter the length of the first side of a Triangle 'b':");

            b = sc.nextDouble();
            if (b >0) {
             break;   
            } else{
                System.out.println("Length Should be Greater than 0...");
            }

        }

        while (true) {
            System.out.println("Enter the length of the first side of a Triangle 'c':");

            c = sc.nextDouble();
            if (c >0) {
             break;   
            } else{
                System.out.println("Length Should be Greater than 0...");
            }

        }

        s = (a + b + c)/2;
        result = s * (s - a) * (s - b) * (s - c);
        area = Math.sqrt(result);

        System.out.println("Area of the Triangle is:"+area);

sc.close();

    }
    
}