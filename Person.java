 abstract class Person {
    protected String name;
    protected int age;
    protected String department;

    // Constructor to initialize common fields
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    // Method to show basic information
    public void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    // Abstract method that subclasses must implement
    public abstract void displayDetails();
}
