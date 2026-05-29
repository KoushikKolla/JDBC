package org.example;

import java.sql.*;

public class EmployeeDAO {

    private Connection con;
    private PreparedStatement ps;
    private Statement st;

    //Constructor
    public EmployeeDAO() throws Exception {
        con = DBConnection.getConnection();
    }

    //INSERT
    public void insert(Employee e) throws Exception {

        String q = "INSERT INTO employee VALUES (?, ?, ?, ?)";
        ps = con.prepareStatement(q);

        ps.setLong(1, e.getId());
        ps.setString(2, e.getName());
        ps.setString(3, e.getDepartment());
        ps.setInt(4, e.getSalary());

        ps.executeUpdate();
        System.out.println("Inserted!");
    }

    //VIEW
    public void view() throws Exception {

        st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employee");

        while (rs.next()) {
            System.out.println(
                    rs.getLong(1) + " " +
                            rs.getString(2) + " " +
                            rs.getString(3) + " " +
                            rs.getInt(4)
            );
        }
    }

    //UPDATE
    public void update(long id, int salary) throws Exception {

        String q = "UPDATE employee SET salary=? WHERE id=?";
        ps = con.prepareStatement(q);

        ps.setInt(1, salary);
        ps.setLong(2, id);

        ps.executeUpdate();
        System.out.println("Updated!");
    }

    // DELETE
    public void delete(long id) throws Exception {

        String q = "DELETE FROM employee WHERE id=?";
        ps = con.prepareStatement(q);

        ps.setLong(1, id);

        ps.executeUpdate();
        System.out.println("Deleted!");
    }

    //  REPORTS
    public void reports() throws Exception {

        st = con.createStatement();

        // Highest salary
        ResultSet rs1 = st.executeQuery(
                "SELECT * FROM employee ORDER BY salary DESC LIMIT 1");

        if (rs1.next()) {
            System.out.println("Highest: " + rs1.getString("name"));
        }

        // Group by dept
        ResultSet rs2 = st.executeQuery(
                "SELECT department, COUNT(*) FROM employee GROUP BY department");

        while (rs2.next()) {
            System.out.println(rs2.getString(1) + " : " + rs2.getInt(2));
        }

        // Average salary
        ResultSet rs3 = st.executeQuery(
                "SELECT department, AVG(salary) FROM employee GROUP BY department");

        while (rs3.next()) {
            System.out.println(rs3.getString(1) + " Avg: " + rs3.getDouble(2));
        }
    }

    // CLOSE CONNECTION (VERY IMPORTANT)
    public void close() throws Exception {
        if (con != null) con.close();
    }
}