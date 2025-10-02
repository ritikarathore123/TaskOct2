import java.util.*;

public class main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Employee DB App ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    dao.addEmployee(new Employee(name, email, salary));
                    break;

                case 2:
                    List<Employee> list = dao.getAllEmployees();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int idU = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nameU = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String emailU = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double salaryU = sc.nextDouble();
                    dao.updateEmployee(new Employee(idU, nameU, emailU, salaryU));
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int idD = sc.nextInt();
                    dao.deleteEmployee(idD);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}