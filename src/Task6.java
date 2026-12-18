import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;

    static void hanoi(int n, char a, char b, char c) {
        calls++;

        if (n == 0)
            return;

        hanoi(n - 1, a, c, b);

        System.out.println("Disk " + n + ": " + a + " -> " + c);
        moves++;

        hanoi(n - 1, b, a, c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        hanoi(n, 'A', 'B', 'C');

        System.out.println("Moves: " + moves);
        System.out.println("Calls: " + calls);
    }
}