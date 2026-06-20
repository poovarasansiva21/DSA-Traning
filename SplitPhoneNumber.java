import java.util.Scanner;

public class SplitPhoneNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String phone = sc.nextLine();

        String[] parts = phone.split("-");

        System.out.println("Area Code : " + parts[0]);
        System.out.println("Exchange  : " + parts[1]);
        System.out.println("Number    : " + parts[2]);
    }
}
