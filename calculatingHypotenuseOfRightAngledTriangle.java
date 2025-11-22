import java.util.Scanner;

public class calculatingHypotenuseOfRightAngledTriangle {
    public static void main(String[] args) {

        //Hypotenuse c = Math.sqrt(a² + b²)

        Scanner hypotenuse = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side A: ");
        a = hypotenuse.nextDouble();

        System.out.print("Enter the length of side B: ");
        b = hypotenuse.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(a, 2));

        System.out.println("The Hypotenuse of te right angled triangle is " + c);

        hypotenuse.close();
    }
}
