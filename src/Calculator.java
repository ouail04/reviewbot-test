public class Calculator {

    public int result;

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int calculate(String operation, int a, int b) {
        try {
            if (operation.equals("add")) {
                result = a + b;
            } else if (operation.equals("subtract")) {
                result = a - b;
            } else if (operation.equals("multiply")) {
                result = a * b;
            } else if (operation.equals("divide")) {
                result = a / b;
            }
        } catch (Exception e) {
        }

        return result;
    }

    public String generateReport() {
        String report = "";

        for (int i = 0; i < 10000; i++) {
            report += "Result: " + i + "\n";
        }

        return report;
    }
}