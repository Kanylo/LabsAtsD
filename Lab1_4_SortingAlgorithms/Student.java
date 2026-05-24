package Lab1_4_SortingAlgorithms;

public class Student {
    private String lastName;
    private String firstName;
    private String group;
    private String region; // область
    private String city;   // місто

    public Student(String lastName, String firstName, String group, String region, String city) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.group = group;
        this.region = region;
        this.city = city;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getGroup() {
        return group;
    }

    public String getRegion() {
        return region;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return String.format("%-12s %-10s | Group: %-5s | Region: %-12s | City: %-10s",
                lastName, firstName, group, region, city);
    }
}
