package SamplePackage;

public class MyClass {

                // PROB 1: TEMP CONVERTER
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

             // PROB2: EVEN NUMB CHECKER
    public static String isEven(int number) {
        if (number % 2 == 0) {
            return "The number is Even";
        } else {
            return "The number is Odd";
        }
    }

                    // PROB3 INCH TO CM CONVERTER
    public static void inchesToCmConverter(double inches) {
        double cm = inches * 2.4;
        System.out.println(inches + " inches is equal to " + cm + " cms.");
    }

                // PROB 4: AREA OF RECT
    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }

                    // Problem 5: RECURS ADD RANGE OF NUMBERS
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0;
        }
        return start + addRangeOfNumbers(start + 1, end);
    }
}