
import java.util.Scanner;

public class PartC_View {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PartC_Controller controller = new PartC_Controller();

        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Dept: ");
                        String dept = sc.next();
                        System.out.print("Marks: ");
                        double marks = sc.nextDouble();

                        controller.addStudent(new PartC_Model(id, name, dept, marks));
                        break;

                    case 2:
                        controller.viewStudents();
                        break;

                    case 3:
                        return;
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
