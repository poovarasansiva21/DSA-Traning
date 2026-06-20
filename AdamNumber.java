import java.util.Scanner;

public class AdamNumber {

    public static int reverse(int num) {
        int rev = 0;

        while (num > 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }

        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int square = num * num;

        int reversedNum = reverse(num);
        int reversedSquare = reversedNum * reversedNum;

        int finalReverse = reverse(reversedSquare);

        if (square == finalReverse) {
            System.out.println("Adam Number");
        } else {
            System.out.println("Not an Adam Number");
        }
    }
}
