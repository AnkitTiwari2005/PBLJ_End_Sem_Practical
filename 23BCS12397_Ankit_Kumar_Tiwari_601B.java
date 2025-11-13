import java.util.Scanner;

public class SimpleUniversityEnrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = "";
        int age = 0;

        try {
            System.out.print("Enter Student Name: ");
            name = sc.nextLine();

            if (name.trim().isEmpty()) {
                throw new Exception("Name cannot be empty!");
            }

            System.out.print("Enter Student Age: ");
            age = sc.nextInt();

            if (age <= 0) {
                throw new Exception("Age must be a positive number!");
            }

            System.out.println("\n--- Student Enrolled Successfully ---");
            System.out.println("Name: " + name);
            System.out.println("Age : " + age);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
