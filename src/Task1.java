import java.util.Scanner;

public class Task1 {
    public static int digitSum(int n, int b, int[] calls) {
        calls[0]++;
        if(n == 0){
            return 0;
        }
        int i = Math.abs(n % b) + digitSum(n / b, b, calls);
        return i;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        if(b < 2) {
            System.out.println("Invalid base");
            return;
        }
        int[] calls = {0};
        System.out.println("Sum: " + digitSum(n, b, calls));
    }
}
