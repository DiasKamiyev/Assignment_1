import java.util.Scanner;

public class Task3 {
    static int calls_1 = 0;
    static int calls_2 = 0;

    static long pwr1(long a, long n, int m) {
        calls_1++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * pwr1(a, n - 1, m)) % m;
    }

    static long pwr2(long a, long n, int m) {
        calls_2++;

        if (n == 0) {
            return 1 % m;
        }

        long half = pwr2(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long n = sc.nextLong();
        int m = sc.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }

        a = Math.floorMod(a, (long) m);

        try {
            System.out.println("First result: " + pwr1(a, n, m));
        } catch (StackOverflowError e) {
            System.out.println("Stack overflow");
        }

        System.out.println("First calls: " + calls_1);

        System.out.println("Second result: " + pwr2(a, n, m));
        System.out.println("Second calls: " + calls_2);
    }
}