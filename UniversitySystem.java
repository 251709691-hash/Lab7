public class UniversitySystem {
    public static void main(String[] args) {

        // Creating a student object
        Student student1 = new Student("omer raheel", 24, "Computer Science", "251709691", 3.85);

        // Creating a teacher object
        Teacher teacher1 = new Teacher("Maryum Iqtidar", 26, "Computer Science", "JAVA", 120000);

        // Displaying student info
        System.out.println("\n=== STUDENT INFO ===");
        student1.displayDetails(); // full info
        student1.displayDetails(false); // demonstrate method overloading

        // Displaying teacher info
        System.out.println("\n=== TEACHER INFO ===");
        teacher1.displayDetails();
        teacher1.giveRaise(10); // show salary raise
    }
}
