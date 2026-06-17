class Student {
    // private data members
    private String name;
    private int age;
    private double marks;

    // getter for name
    public String getName() {
        return name;
    }

    // setter for name
    public void setName(String name) {
        this.name = name;
    }

    // getter for age
    public int getAge() {
        return age;
    }

    // setter for age with validation
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive");
        }
    }

    // getter for marks
    public double getMarks() {
        return marks;
    }

    // setter for marks with validation
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Marks must be between 0 and 100");
        }
    }
}

// Main class
public class EncapsulationDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Raj");
        s1.setAge(20);
        s1.setMarks(85.5);
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
        System.out.println("Student Marks: " + s1.getMarks());
    }
}
