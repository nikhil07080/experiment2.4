import java.sql.*;

public class EmployeeFetch {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database"; // replace with your DB name
        String user = "root";  // replace with your DB username
        String password = "";  // replace with your DB password

        try {
            // Load JDBC Driver (not required in modern JDBC, but can still be used)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Get the connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // Create statement and execute the query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT EmpID, Name, Salary FROM Employee");

            // Display the records
            System.out.println("EmpID\tName\tSalary");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.printf("%d\t%s\t%.2f\n", id, name, salary);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}