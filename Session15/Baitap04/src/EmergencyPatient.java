public class EmergencyPatient {

    private String id;
    private String name;
    private int priority; // 1: cấp cứu, 2: thường
    private long arrivalOrder; // để giữ FIFO

    public EmergencyPatient(String id, String name,
                            int priority, long arrivalOrder) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }

    public int getPriority() {
        return priority;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Tên: " + name +
                ", Mức độ: " + priority;
    }
}