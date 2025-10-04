import java.util.ArrayList;
import java.util.Scanner;

public class studentattendance {
    public static void main(String[] args){
        ArrayList<String> presentStudents = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== Attendance Manager ===");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Remove Student");
            System.out.println("3. View Present Students");
            System.out.println("4. Check if Student is Present");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter student name to mark present: ");
                    String name = scanner.nextLine();
                    presentStudents.add(name);
                    System.out.println(name + " marked present.");
                    break;
                case 2:
                    System.out.println("Enter the student name to remove: ");
                    String removeName = scanner.nextLine();
                    if (presentStudents.remove(removeName)) {
                        System.out.println(removeName + " removed.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 3:
                    System.out.println("Present Students: " + presentStudents);
                    break;
                case 4:
                    System.out.print("Enter student name to search: ");
                    String searchName = scanner.nextLine();
                    if (presentStudents.contains(searchName)) {
                        System.out.println(searchName + " is present.");
                    } else {
                        System.out.println(searchName + " is absent.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting Attendance Manager...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);


        scanner.close();
    }
}

