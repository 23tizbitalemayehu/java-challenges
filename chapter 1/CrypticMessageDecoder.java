public class CrypticMessageDecoder {

import java.util.Scanner;

    public class CrypticDecoder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the cryptic integer: ");
            int num = sc.nextInt();
            int digits = (int)Math.log10(num);
            int firstDigit = num / (int)Math.pow(10, digits);
            int lastDigit = num % 10;
            int secondDigit = (num / (int)Math.pow(10, digits - 1)) % 10;
            int secondLastDigit = (num / 10) % 10;

            int product = firstDigit * lastDigit;
            int sum = secondDigit + secondLastDigit;

            String finalCode = "" + product + sum;
            System.out.println("The decrypted code is: " + finalCode);
        }
    }

}
