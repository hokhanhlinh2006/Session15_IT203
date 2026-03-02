public class EmergencyPatient extends Patient {

    private int priorityLevel;

    public EmergencyPatient(String id, String fullName,
                            int age, String medicalCondition,
                            int priorityLevel) {
        super(id, fullName, age, medicalCondition);
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Mức độ ưu tiên: " + priorityLevel);
    }
}