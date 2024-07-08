import java.util.*;

public class Main {

    public static List<Integer> sieveOfSundaram(int n) {
        // Calculate the limit of array size
        int limit = (n - 1) / 2;

        // Initialize the boolean array
        boolean[] marked = new boolean[limit + 1];
        Arrays.fill(marked, false);

        // Marking all numbers of the form i + j + 2ij as true
        for (int i = 1; i <= limit; i++) {
            for (int j = i; (i + j + 2 * i * j) <= limit; j++) {
                marked[i + j + 2 * i * j] = true;
            }
        }

        // Handling the case of number 2 explicitly
        List<Integer> primes = new ArrayList<>();
        if (n > 2) {
            primes.add(2);
        }

        // All other primes are of the form 2*i + 1 where marked[i] is false
        for (int i = 1; i <= limit; i++) {
            if (!marked[i]) {
                primes.add(2 * i + 1);
            }
        }

        return primes;
    }

    public static void main(String[] args) {
        int n = 3; // Example: Generate primes up to 50
        List<Integer> primes = sieveOfSundaram(n);

        System.out.println("Prime numbers up to " + n + ":");
        System.out.println(primes);
    }
}
