class Student extends Person {
    private String rollNumber;
    private double gpa;

    // Constructor using super() to call base class constructor
    public Student(String name, int age, String department, String rollNumber, double gpa) {
        super(name, age, department);
        this.rollNumber = rollNumber;
        this.gpa = gpa;
    }

    // Implementation of the abstract method
    @Override
    public void displayDetails() {
        System.out.println("----- Student Details -----");
        displayBasicInfo();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("GPA: " + gpa);
    }

    // Overloaded version that optionally shows GPA
    public void displayDetails(boolean showGPA) {
        System.out.println("----- Student Details (Custom View) -----");
        displayBasicInfo();
        System.out.println("Roll Number: " + rollNumber);
        if (showGPA) {
            System.out.println("GPA: " + gpa);
        } else {
            System.out.println("GPA: [Hidden]");
        }
    }
}
