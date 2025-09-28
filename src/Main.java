import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Προσθήκη Φοιτητή");
            System.out.println("2. Προβολή Όλων");
            System.out.println("3. Ενημέρωση Φοιτητή");
            System.out.println("4. Διαγραφή Φοιτητή");
            System.out.println("0. Έξοδος");
            System.out.print("Επιλογή: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Όνομα: ");      String name = sc.nextLine();
                    System.out.print("Ηλικία: ");     int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Τμήμα: ");      String dept = sc.nextLine();
                    System.out.print("GPA: ");        double gpa = sc.nextDouble();
                    dao.addStudent(new Student(name, age, dept, gpa));
                }
                case 2 -> {
                    List<Student> list = dao.getAllStudents();
                    if (list.isEmpty() ) {
                    	System.out.println("--- Η λίστα είναι κενή ---");
                    } else {
                    System.out.println("\nID | Όνομα | Ηλικία | Τμήμα | GPA");
                    System.out.println("--------------------------------------");
                    list.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.print("ID φοιτητή: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Νέο Όνομα: ");  String name = sc.nextLine();
                    System.out.print("Νέα Ηλικία: "); int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Νέο Τμήμα: ");  String dept = sc.nextLine();
                    System.out.print("Νέο GPA: ");    double gpa = sc.nextDouble();
                    dao.updateStudent(new Student(id, name, age, dept, gpa));
                }
                case 4 -> {
                    System.out.print("ID για διαγραφή: ");
                    int id = sc.nextInt();
                    dao.deleteStudent(id);
                }
                case 0 -> {
                    System.out.println("👋 Έξοδος...");
                    return;
                }
                default -> System.out.println("⚠️ Μη έγκυρη επιλογή.");
            }
        }
    }
}
