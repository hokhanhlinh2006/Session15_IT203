import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        MedicationProcessChecker checker =
                new MedicationProcessChecker();

        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập các thao tác cách nhau bởi dấu cách:");
        System.out.println("Ví dụ: PUSH PUSH POP POP");

        String input = sc.nextLine();

        String[] actions = input.split(" ");

        boolean result = checker.checkProcess(actions);

        if (!result) {
            System.out.println("Quy trình KHÔNG hợp lệ.");
        }

        checker.reset();
    }
}