import java.util.Stack;

public class Patient extends Person {

    protected String medicalCondition;
    protected Stack<String> history;

    public Patient(String id, String fullName,
                   int age, String medicalCondition) {
        super(id, fullName, age);
        this.medicalCondition = medicalCondition;
        this.history = new Stack<>();
    }

    public void addHistory(String record) {
        history.push(record);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("Chưa có lịch sử điều trị.");
            return;
        }

        System.out.println("=== LỊCH SỬ ĐIỀU TRỊ (mới nhất trước) ===");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

    @Override
    public void showInfo() {
        System.out.println("ID: " + id +
                ", Tên: " + fullName +
                ", Tuổi: " + age +
                ", Bệnh: " + medicalCondition);
    }
}