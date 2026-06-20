import java.util.Scanner;

public class PrintDigitsWithSpace {

    public static void printDigits(int num) {
        if (num == 0) {
            return;
        }

        printDigits(num / 10);
        System.out.print(num % 10 + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        printDigits(num);
    }
}
