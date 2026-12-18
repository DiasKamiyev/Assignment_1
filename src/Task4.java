import java.util.Scanner;

public class Task4 {
    static int calls = 0;

    static long G(int n, long p, long q) {
        calls++;

        if (n == 0)
            return p;

        if (n == 1)
            return q;

        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Result: " + G(n, p, q));
        System.out.println("Calls: " + calls);
    }
}