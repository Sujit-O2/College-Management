import java.sql.*;

public class adminSql {

    private static final String URL = "jdbc:mysql://localhost:3306/adminn";
    private static final String USER = "root";
    private static final String PASSWORD = "tAPASWINI";

    public String id, name, gender, branch, exp, address, post;

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ✅ Login
    public void adminLoginSql(long id, String pass) {
        String query = "SELECT * FROM details WHERE id=? AND pass=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setLong(1, id);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    this.name = rs.getString("name");
                    this.id = rs.getString("id");
                    this.post = rs.getString("post");
                    this.exp = rs.getString("exp");
                    this.gender = rs.getString("gender");
                    this.address = rs.getString("address");
                } else {
                    System.out.println("❌ Invalid ID or password.");
                }
            }
        } catch (Exception e) {
            System.err.println("Login Error: " + e.getMessage());
        }
    }

    // ✅ Signup
    public void adminSignupSql(String name, long id, String post, String exp, String gender, String address, String pass) {
        String query = "INSERT INTO details(name, id, post, exp, gender, address, pass) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setLong(2, id);
            ps.setString(3, post);
            ps.setString(4, exp);
            ps.setString(5, gender);
            ps.setString(6, address);
            ps.setString(7, pass);
            ps.executeUpdate();

            System.out.println("✅ Admin registered successfully.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("⚠️ ID already exists! Please use a different one.");
        } catch (Exception e) {
            System.err.println("Signup Error: " + e.getMessage());
        }
    }

    // ✅ Update
    public void adminUpdateSql(String id, String value, String DType) {
        String field;
        switch (DType.toLowerCase()) {
            case "password":
                field = "pass";
                break;
            case "exp":
                field = "exp";
                break;
            default:
                field = "address";
                break;
        }

        String query = "UPDATE details SET " + field + "=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, value);
            ps.setString(2, id);
            int updated = ps.executeUpdate();

            if (updated > 0)
                System.out.println("✅ Admin " + field + " updated successfully.");
            else
                System.out.println("⚠️ No record found with ID: " + id);

        } catch (Exception e) {
            System.err.println("Update Error: " + e.getMessage());
        }
    }
}
