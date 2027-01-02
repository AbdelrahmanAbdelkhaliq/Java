import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* scanner object, in heap */
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();   // Scans until enter

        System.out.print("Enter your First Name: ");
        String firstName = scanner.next();  // Scans until space

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();        // Scans int

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();  // scans float

        System.out.println("Your name is: " + name);
        System.out.println("Your GPA is: " + gpa);
        System.out.println("Your First name is: " + firstName);
        System.out.println("Your age is: " + age);

        /* Freeing the object from the heap */
        scanner.close();
    }
}
