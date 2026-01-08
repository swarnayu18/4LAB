import java.util.Scanner;

// Abstract class (RENAMED to avoid conflict)
abstract class StudentAbs {
    int rollNo;
    long regNo;

    // Method to take user input
    void getInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();

        System.out.print("Enter Registration No: ");
        regNo = sc.nextLong();
    }

    // Abstract method
    abstract void course();
}

// Subclass
class Kiitian extends StudentAbs {

    @Override
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }

    void display() {
        System.out.println("\nRollno - " + rollNo);
        System.out.println("Registration no - " + regNo);
    }
}

// Driver class
public class AbstractDemo {
    public static void main(String[] args) {

        Kiitian k = new Kiitian();

        // User input
        k.getInput();

        // Output
        k.display();
        k.course();
    }
}