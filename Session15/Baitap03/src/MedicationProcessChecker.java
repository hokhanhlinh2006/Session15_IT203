import java.util.Stack;

public class MedicationProcessChecker {

    private Stack<String> stack;

    public MedicationProcessChecker() {
        stack = new Stack<>();
    }

    public boolean checkProcess(String[] actions) {

        for (int i = 0; i < actions.length; i++) {

            String action = actions[i];

            if (action.equalsIgnoreCase("PUSH")) {
                stack.push("Thuốc");
            }

            else if (action.equalsIgnoreCase("POP")) {

                if (stack.isEmpty()) {
                    System.out.println("Lỗi tại bước " + (i + 1) +
                            ": POP khi chưa có thuốc nào được phát.");
                    return false;
                }

                stack.pop();
            }

            else {
                System.out.println("Hành động không hợp lệ tại bước " + (i + 1));
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Ca trực kết thúc nhưng vẫn còn "
                    + stack.size() + " thuốc chưa hoàn tất.");
            return false;
        }

        System.out.println("Quy trình hợp lệ!");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}