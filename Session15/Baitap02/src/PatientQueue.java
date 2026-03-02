import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

    private Queue<Patient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    // enqueue
    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println("Đã thêm bệnh nhân vào hàng đợi.");
    }

    // dequeue
    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào đang chờ!");
            return null;
        }

        Patient p = queue.poll();
        System.out.println("Đang gọi khám: " + p);
        return p;
    }

    // peek
    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống!");
            return null;
        }

        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào trong hàng đợi.");
            return;
        }

        System.out.println("=== DANH SÁCH BỆNH NHÂN ĐANG CHỜ ===");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}