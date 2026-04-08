import java.util.Scanner;

public class problem3 {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double rectangleArea(double l, double w) {
        return l * w;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();
        double l = sc.nextDouble();
        double w = sc.nextDouble();

        System.out.println(circleArea(r));
        System.out.println(rectangleArea(l, w));
        sc.close();
    }
}