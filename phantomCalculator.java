import java.util.Scanner;

public class phantomCalculator {
    public static void main(String[] args) {
        // This program calculates the circumference, area & volume of a circle once the radius is given
        // circumference = 2 * Math.PI * radius;
        // area = Math.PI * Math.pow(radius, 2);
        // volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3)

        Scanner circle = new Scanner(System.in);

        double radius;

        System.out.print("Enter the radius of the circle: ");
        radius = circle.nextDouble();

        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * Math.pow(radius, 2);
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.println("\n----------------------------------");
        System.out.println("The circumference of the circle is " + circumference);
        System.out.println("The area of the circle is " + area);
        System.out.println("The volume of the circle is " + volume);

        System.out.print("\nWill you like these values to be rounded up to the nearest whole number (True/False): ");
        boolean responseAfterCalculations;
        responseAfterCalculations = circle.nextBoolean();

        System.out.println("\n---------------------------------------------------------------");
        if(responseAfterCalculations) {
            System.out.println("The rounded up circumference = " + Math.round(circumference));
            System.out.println("The rounded up area = " + Math.round(area));
            System.out.println("The rounded up volume = " + Math.round(volume));
            System.out.println("In your note do not forget to add the SI unit given to you!");
            System.out.println("\nThank you for calculating with our product. Feel free to contact us for suggestions");
        }
        else {
            System.out.println("Thank you for calculating with the Phantom Calculator. Feel free to contact us for feedbacks & suggestions");
        }
        circle.close();
    }
}

