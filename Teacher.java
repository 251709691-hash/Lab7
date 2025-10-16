class Teacher extends Person {
    private String subject;
    private double salary;

    // Constructor to initialize all attributes
    public Teacher(String name, int age, String department, String subject, double salary) {
        super(name, age, department);
        this.subject = subject;
        this.salary = salary;
    }

    // Implementation of abstract method
    @Override
    public void displayDetails() {
        System.out.println("----- Teacher Details -----");
        displayBasicInfo();
        System.out.println("Subject: " + subject);
        System.out.println("Salary: Rs " + salary);
    }

    // Method to increase salary by a given percentage
    public void giveRaise(double percentage) {
        salary += salary * (percentage / 100);
        System.out.println("Salary increased by " + percentage + "%!");
        System.out.println("New Salary: Rs " + salary);
    }
}
