package Lab1_5_SearchAlgorithms;

public class Student {
    private String lastName;
    private String firstName;
    private double gpa; // unique key for sorting and searching
    private int course;
    private String phoneNumber; // e.g. "+380671234567"

    public Student(String lastName, String firstName, double gpa, int course, String phoneNumber) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.gpa = gpa;
        this.course = course;
        this.phoneNumber = phoneNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCourse() {
        return course;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Extracted mobile operator based on Ukrainian phone prefixes
    public String getMobileOperator() {
        if (phoneNumber == null || phoneNumber.length() < 6) {
            return "Unknown";
        }
        // Extract prefix, e.g. "+38097..." -> "097" (Kyivstar)
        // Let's check common prefixes:
        // 067, 096, 097, 098 -> Kyivstar
        // 050, 066, 095, 099 -> Vodafone
        // 063, 073, 093 -> lifecell
        String cleanPhone = phoneNumber.replaceAll("[^0-9]", "");
        if (cleanPhone.startsWith("380")) {
            cleanPhone = cleanPhone.substring(2); // e.g. "097..."
        }
        if (cleanPhone.length() >= 3) {
            String prefix = cleanPhone.substring(0, 3);
            switch (prefix) {
                case "067": case "096": case "097": case "098":
                    return "Kyivstar";
                case "050": case "066": case "095": case "099":
                    return "Vodafone";
                case "063": case "073": case "093":
                    return "lifecell";
                default:
                    return "Other (" + prefix + ")";
            }
        }
        return "Unknown";
    }

    @Override
    public String toString() {
        return String.format("%-12s %-10s | GPA: %.2f | Phone: %s (%s)",
                lastName, firstName, gpa, phoneNumber, getMobileOperator());
    }
}
