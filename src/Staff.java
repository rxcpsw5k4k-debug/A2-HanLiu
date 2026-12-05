public class Staff {
    
    private int staffId;
    private String name;
    private int age;
    private String role;

    public Staff(int staffId, String name, int age, String role) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.role = role;
    }
    public Staff(int staffId, String name, int age) {
        this(staffId, name, age, "staff");
    }

    public int getStaffId() { return staffId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return "Staff{ID=" + staffId + ", Name=" + name + ", Age=" + age + ", Role=" + role + "}";
    }
    public void performInspection(Inspectable item) {
        item.closeForInspection();
        item.recordInspectionResult("Passed inspection");
        item.reopenAfterInspection();
    }
}
