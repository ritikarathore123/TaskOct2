import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    Connection conn;

    public EmployeeDAO() {
        conn = DBConnection.getConnection();
    }

    // Add Employee
    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees(name,email,salary) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setDouble(3, emp.getSalary());
            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Employees
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
                list.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update Employee
    public void updateEmployee(Employee emp) {
        String sql = "UPDATE employees SET name=?, email=?, salary=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setDouble(3, emp.getSalary());
            ps.setInt(4, emp.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Employee Updated!");
            else System.out.println("Employee not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Employee Deleted!");
            else System.out.println("Employee not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}