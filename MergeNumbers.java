import java.util.Scanner;

public class MergeNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String num1 = sc.next();
        String num2 = sc.next();

        String merged = num1 + num2;

        System.out.println("Merged Number = " + merged);
    }
}
