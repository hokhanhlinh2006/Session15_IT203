import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PatientQueue pq = new PatientQueue();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm bệnh nhân");
            System.out.println("2. Gọi khám");
            System.out.println("3. Xem bệnh nhân tiếp theo");
            System.out.println("4. Hiển thị hàng đợi");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập ID: ");
                    String id = sc.nextLine();

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());

                    Patient p = new Patient(id, name, age);
                    pq.addPatient(p);
                    break;

                case 2:
                    pq.callNextPatient();
                    break;

                case 3:
                    Patient next = pq.peekNextPatient();
                    if (next != null) {
                        System.out.println("Bệnh nhân tiếp theo: " + next);
                    }
                    break;

                case 4:
                    pq.displayQueue();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}