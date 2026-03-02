import java.util.PriorityQueue;

public class EmergencyQueue {

    private PriorityQueue<EmergencyPatient> queue;
    private long counter = 0; // đếm thứ tự đến

    public EmergencyQueue() {

        queue = new PriorityQueue<>(
                (a, b) -> {
                    if (a.getPriority() != b.getPriority()) {
                        return a.getPriority() - b.getPriority();
                    }
                    return Long.compare(
                            a.getArrivalOrder(),
                            b.getArrivalOrder()
                    );
                }
        );
    }

    public void addPatient(String id, String name, int priority) {
        queue.add(new EmergencyPatient(
                id, name, priority, counter++));
    }

    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân!");
            return null;
        }

        EmergencyPatient p = queue.poll();
        System.out.println("Đang khám: " + p);
        return p;
    }

    public void displayQueue() {
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}