import SamplePackage.MyClass;
import java.util.Scanner;

// STEP1: import the package and Scanner
public class App {
    public static void main(String[] args) {

        // STEP2: initialize the Scanner and choice variable
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        // STEP3: display the menu repeatedly until the user chooses 0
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

            // STEP4: check the user's choice using switch
            switch (choice) {

                case 1:
                    // STEP5: get Celsius input and convert it to Fahrenheit
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = scanner.nextDouble();

                    double fahrenheit = MyClass.celsiusToFahrenheit(celsius);
                    System.out.println("Equivalent Fahrenheit: " + fahrenheit);
                    break;

                case 2:
                    // STEP6: get an integer and check if it is even or odd
                    System.out.print("Enter an integer: ");
                    int num = scanner.nextInt();

                    System.out.println(MyClass.isEven(num));
                    break;

                case 3:
                    // STEP7: get inches input and convert it into centimeters
                    System.out.print("Enter value in inches: ");
                    double inches = scanner.nextDouble();

                    MyClass.inchesToCmConverter(inches);
                    break;

                case 4:
                    // STEP8: get the length and width to calculate the area
                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();

                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();

                    double area = MyClass.areaOfRectangle(length, width);
                    System.out.println("Area of the rectangle: " + area);
                    break;

                case 5:
                    // STEP9: get the starting and ending numbers and calculate their sum
                    System.out.print("Start Num: ");
                    int start = scanner.nextInt();

                    System.out.print("End Num: ");
                    int end = scanner.nextInt();

                    int sum = MyClass.addRangeOfNumbers(start, end);
                    System.out.println("The sum of the numbers between " + start + " and " + end + " is: " + sum);
                    break;

                case 0:
                    // STEP10: display the exit message
                    System.out.println("Exiting program...");
                    break;

                default:
                    // STEP10: display an error message if the choice is invalid
                    System.out.println("Invalid choice! Please enter a number between 0 and 5.");
                    break;
            }
        }

        // STEP11: close the Scanner and end the program
        scanner.close();
    }
}