public class Course {

    private String title;
    private String instructor;
    private double price;
    private int hours;
    private int capacity; // Task 1

    // Task 3: 
    public Course() {
        this.title = "Untitled";
        this.instructor = "Unknown";
        this.price = 1.0;
        this.hours = 1;
        this.capacity = 1;
    }

    // Task 3: 
    public Course(String title, String instructor, double price, int hours, int capacity) {
        setTitle(title);
        setInstructor(instructor);
        setPrice(price);
        setHours(hours);
        setCapacity(capacity);
    }

   
    public String getTitle()      { return title; }
    public String getInstructor() { return instructor; }
    public double getPrice()      { return price; }
    public int getHours()         { return hours; }
    public int getCapacity()      { return capacity; }

    
    public void setTitle(String title)         { this.title = title; }
    public void setInstructor(String instr)    { this.instructor = instr; }
    public void setHours(int hours)            { this.hours = hours; }

    // Task 2: 
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Must be > 0.");
        }
    }

    // Task 1
    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            System.out.println("Invalid capacity. Must be > 0.");
        }
    }

    public void displayInfo() {
        System.out.println("Title      : " + title);
        System.out.println("Instructor : " + instructor);
        System.out.println("Price      : " + price + " DA");
        System.out.println("Hours      : " + hours);
        System.out.println("Capacity   : " + capacity);
        System.out.println("---------------------------");
    }
}