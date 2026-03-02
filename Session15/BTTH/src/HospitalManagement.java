import java.util.*;

public class HospitalManagement implements IManagement {

    private Queue<Patient> queue = new LinkedList<>();
    private Scanner sc = new Scanner(System.in);

    // ================= ADD =================
    @Override
    public void add() {

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Tình trạng bệnh: ");
        String condition = sc.nextLine();

        System.out.print("Có phải cấp cứu? (y/n): ");
        String type = sc.nextLine();

        if (type.equalsIgnoreCase("y")) {

            System.out.print("Mức độ ưu tiên: ");
            int level = Integer.parseInt(sc.nextLine());

            EmergencyPatient ep =
                    new EmergencyPatient(id, name, age,
                            condition, level);

            ((LinkedList<Patient>) queue).addFirst(ep);
        } else {

            Patient p =
                    new Patient(id, name, age, condition);
            queue.add(p);
        }

        System.out.println("Đã thêm bệnh nhân.");
    }

    // ================= DISPLAY =================
    @Override
    public void display() {

        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }

        for (Patient p : queue) {
            p.showInfo();
            System.out.println("-------------------");
        }
    }

    // ================= SEARCH =================
    @Override
    public void search() {

        System.out.print("Nhập ID cần tìm: ");
        String id = sc.nextLine();

        for (Patient p : queue) {
            if (p.id.equalsIgnoreCase(id)) {
                p.showInfo();
                return;
            }
        }

        System.out.println("Không tìm thấy.");
    }

    // ================= SORT =================
    @Override
    public void sort() {

        List<Patient> list =
                new ArrayList<>(queue);

        list.sort((a, b) -> a.age - b.age);

        queue.clear();
        queue.addAll(list);

        System.out.println("Đã sắp xếp theo tuổi.");
    }

    // ================= CALL PATIENT =================
    public void callPatient() {

        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân.");
            return;
        }

        Patient p = queue.poll();

        System.out.println("Đang khám:");
        p.showInfo();

        System.out.print("Nhập chẩn đoán: ");
        String result = sc.nextLine();

        p.addHistory(result);

        System.out.println("Đã cập nhật lịch sử.");
    }

    // ================= VIEW HISTORY =================
    public void viewHistory() {

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        for (Patient p : queue) {
            if (p.id.equalsIgnoreCase(id)) {
                p.showHistory();
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }

    // ================= MENU =================
    public void menu() {

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Đăng ký khám");
            System.out.println("2. Gọi khám");
            System.out.println("3. Xem hàng đợi");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Sắp xếp");
            System.out.println("6. Xem lịch sử");
            System.out.println("0. Thoát");

            int choice =
                    Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: add(); break;
                case 2: callPatient(); break;
                case 3: display(); break;
                case 4: search(); break;
                case 5: sort(); break;
                case 6: viewHistory(); break;
                case 0: return;
                default:
                    System.out.println("Sai lựa chọn.");
            }
        }
    }
}