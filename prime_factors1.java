public class PrimeFactors {
    public static void main(String[] args) {
        int num = 84; // You can change this number to test with other values

        System.out.print("Prime factors of " + num + " are: ");

        // Divide by 2 until it becomes odd
        while (num % 2 == 0) {
            System.out.print(2 + " ");
            num /= 2;
        }

        // Now num is odd, so we check odd numbers starting from 3
        for (int i = 3; i <= num; i += 2) {
            while (num % i == 0) {
                System.out.print(i + " ");
                num /= i;
            }
        }

        // If remaining num is still > 2, it's a prime factor
        if (num > 2) {
            System.out.print(num);
        }
    }
}
