import java.util.Scanner;

public class problem1 {
    static int findSum(int a, int b, int c) {
        return a + b + c;
    }

    static double findAverage(int sum) {
        return sum / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int sum = findSum(a, b, c);
        double avg = findAverage(sum);

        System.out.println(sum);
        System.out.println(avg);

        sc.close();
    }
}