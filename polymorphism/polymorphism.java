// Abstract class
abstract class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method
    abstract void displayDetails();
}

// Derived class 1
class Student extends Person {
    int studentId;

    Student(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    // Overriding abstract method
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student ID: " + studentId);
    }
}

// Derived class 2
class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Overriding abstract method
    void displayDetails() {
        System.out.println("Teacher Name: " + name);
        System.out.println("Teacher Age: " + age);
        System.out.println("Subject: " + subject);
    }
}

// Main class
public class polymorphism {
    public static void main(String[] args) {

        // Runtime polymorphism — reference of abstract class, object of subclass
        Person p;

        p = new Student("Prem", 21, 101);
        p.displayDetails(); // Calls Student version

        System.out.println("----------------");

        p = new Teacher("Rahul", 35, "Mathematics");
        p.displayDetails(); // Calls Teacher version
    }
}
