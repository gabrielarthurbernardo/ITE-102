import SamplePackage.MyClass;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("-------------------------------------");
            System.out.println("             MENU OPTIONS            ");
            System.out.println("-------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");

            System.out.print("\nEnter your Choice: ");
            choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                double celsius = scanner.nextDouble();

                   double fahrenheit = MyClass.celsiusToFahrenheit(celsius);
                   System.out.println("Equivalent Fahrenheit: " + fahrenheit);
                   break;

             case 2:
                System.out.print("Enter an integer: ");
                int num = scanner.nextInt();

                   System.out.println(MyClass.isEven(num));
                break;

             case 3:
                System.out.print("Enter value in inches: ");
                double inches = scanner.nextDouble();

                MyClass.inchesToCmConverter(inches);
                break;

            case 4:
                 System.out.print("Enter length: ");
                double length = scanner.nextDouble();

                System.out.print("Enter width: ");
                double width = scanner.nextDouble();

                double area = MyClass.areaOfRectangle(length, width);
                System.out.println("Area of the rectangle: " + area);
                break;

            case 5:
                System.out.print("Start Num: ");
                int start = scanner.nextInt();

                System.out.print("End Num: ");
                int end = scanner.nextInt();

                int sum = MyClass.addRangeOfNumbers(start, end);
                System.out.println("The sum of the numbers between " + start + " and " + end + " is: " + sum);
                break;

            case 0:
                System.out.println("Exiting program...");
                break;

            default:
                System.out.println("Invalid choice! Please enter a number between 0 and 5.");
                    break;
            }
        }
            scanner.close();
    }
}