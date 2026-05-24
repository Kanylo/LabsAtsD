package Lab1_3_BinaryTree;

public class Student {
    private String lastName;
    private int course;
    private int id; // student ticket number (key)
    private double gpa;
    private String citizenship;

    public Student(String lastName, int course, int id, double gpa, String citizenship) {
        this.lastName = lastName;
        this.course = course;
        this.id = id;
        this.gpa = gpa;
        this.citizenship = citizenship;
    }

    public String getLastName() {
        return lastName;
    }

    public int getCourse() {
        return course;
    }

    public int getId() {
        return id;
    }

    public double getGpa() {
        return gpa;
    }

    public String getCitizenship() {
        return citizenship;
    }

    @Override
    public String toString() {
        return String.format("%-12s | Course: %d | ID: %-5d | GPA: %.2f | Citizenship: %s",
                lastName, course, id, gpa, citizenship);
    }
}
