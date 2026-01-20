public class ConvertToCentimeters {

    public static void main(Strings[] args) {

        System.out.println("5ft, 8in = " + ConvertToCentimeters(feet: 5, inches: 8) + "cm");
        System.out.println("68in = " + ConvertToCentimeters(inches: 68) + "cm");

    }

    public static double ConvertToCentimeters(int inches) {

        return inches * 2.54;
    }

    public static double ConvertToCentimeters(int feet, int inches) {

        return ((feet * 12) + inches) * 2.54;
    } 
}