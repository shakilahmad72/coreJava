public class PrimeNumberChallenge {



    public static void main(String[] args) {

        System.out.println("0 is " + (isPrime(wholeNumber: 0) ? " " : "NOT ") + "a prime number");
        System.out.println("1 is " + (isPrime(wholeNumber: 1) ? " " : "NOT ") + "a prime number");
        System.out.println("2 is " + (isPrime(wholeNumber: 2) ? " " : "NOT ") + "a prime number");
        System.out.println("3 is " + (isPrime(wholeNumber: 3) ? " " : "NOT ") + "a prime number");

        System.out.println("8 is " + (isPrime(wholeNumber: 8) ? " " : "NOT ") + "a prime number");
        System.out.println("17 is " + (isPrime(wholeNumber: 17) ? " " : "NOT ") + "a prime number");

    }

    public static boolean isPrime(int wholeNumber) {

        if (wholeNumber <= 2) {
            return (wholeNumber == 2);
        }

        for (int divisor = 2; divisor <= wholeNumber / 2; divisor++) {
            if (wholeNumber % divisor == 0) {
                return false;
            }
        }

        return true;
    }

}