public class MainApp {
    public static void main(String[] args) {

        Course course1 = new Course();
        course1.setTitle("Java Fundamentals");
        course1.setInstructor("Dr. Ahmed");
        course1.setPrice(15000.0);
        course1.setHours(40);

        Course course2 = new Course();
        course2.setTitle("Data Structures");
        course2.setInstructor("Dr. Amina");
        course2.setPrice(18000.0);
        course2.setHours(60);

        // Task 1:
        course1.setCapacity(30);
        course2.setCapacity(25);

        System.out.println("=== Course 1 ===");
        course1.displayInfo();
        System.out.println("=== Course 2 ===");
        course2.displayInfo();

        System.out.println("Course 1 price is: " + course1.getPrice() + " DA");

        course1.setPrice(14000.0);
        System.out.println("Course 1 after price update");
        course1.displayInfo();

        //  Task 2: 
        System.out.println("\n Testing validation on course1 ");

        course1.setCapacity(0);      
        course1.displayInfo();
        course1.setCapacity(-5);     
        course1.displayInfo();
        course1.setPrice(-100.0);    
        course1.displayInfo();

        //  Task 3:
        System.out.println("\n Course 3 (parameterized constructor)");
        Course course3 = new Course("OOP Advanced", "Dr. Brahim", 20000.0, 60, 35);
        course3.displayInfo();

        
        
    }
}