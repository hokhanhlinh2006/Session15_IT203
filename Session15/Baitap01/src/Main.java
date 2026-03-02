import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        MedicalRecordHistory record = new MedicalRecordHistory();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm chỉnh sửa");
            System.out.println("2. Undo");
            System.out.println("3. Xem chỉnh sửa gần nhất");
            System.out.println("4. Hiển thị lịch sử");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập mô tả chỉnh sửa: ");
                    String desc = sc.nextLine();

                    System.out.print("Nhập thời gian: ");
                    String time = sc.nextLine();

                    EditAction action = new EditAction(desc, time);
                    record.addEdit(action);
                    break;

                case 2:
                    record.undoEdit();
                    break;

                case 3:
                    EditAction latest = record.getLatestEdit();
                    if (latest != null) {
                        System.out.println("Chỉnh sửa gần nhất: " + latest);
                    }
                    break;

                case 4:
                    record.displayHistory();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}