import java.sql.*;

public class userSql {

    // ✅ Database constants
    private static final String DB_URL = "jdbc:mysql://localhost:3306/user";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "tAPASWINI";

    // ✅ User Data Fields
    public String id, name, gender, branch, exp, address, qualifi;

    // ✅ Private method to connect to DB
    private Connection connect() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    // ✅ User Login Method
    public boolean userLoginSql(long id, String pass) {
        String query = "SELECT * FROM details WHERE id = ? AND pass = ?";
        boolean isValid = false;

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, String.valueOf(id));
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                this.name = rs.getString("name");
                this.id = rs.getString("id");
                this.qualifi = rs.getString("qualifi");
                this.branch = rs.getString("branch");
                this.exp = rs.getString("exp");
                this.gender = rs.getString("gender");
                this.address = rs.getString("address");
                isValid = true;
            }

        } catch (Exception e) {
            System.err.println("Login failed: " + e.getMessage());
        }

        return isValid;
    }

    // ✅ Signup Method
    public boolean userSignupSql(String name, long id, String qualifi,
                                 String branch, String exp, String gender,
                                 String address, String pass) {
        String query = "INSERT INTO details (name, id, qualifi, branch, exp, gender, address, pass) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setLong(2, id);
            ps.setString(3, qualifi);
            ps.setString(4, branch);
            ps.setString(5, exp);
            ps.setString(6, gender);
            ps.setString(7, address);
            ps.setString(8, pass);

            ps.executeUpdate();
            System.out.println("✅ Signup successful for user: " + name);
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("⚠️ ID already exists for user: " + id);
        } catch (Exception e) {
            System.err.println("⚠️ Signup failed: " + e.getMessage());
        }

        return false;
    }

    // ✅ Update Method (Password / Qualification / Address)
    public boolean userUpdateSql(String id, String value, String fieldType) {
        String column;
        switch (fieldType.toLowerCase()) {
            case "password":
                column = "pass";
                break;
            case "qualification":
                column = "qualifi";
                break;
            case "branch":
                column = "branch";
                break;
            default:
                column = "address";
        }

        String query = "UPDATE details SET " + column + " = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, value);
            ps.setString(2, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Updated " + fieldType + " for user ID: " + id);
                return true;
            }

        } catch (Exception e) {
            System.err.println("⚠️ Update failed: " + e.getMessage());
        }

        return false;
    }

    public void userDetails(String id2) {
         String query = "SELECT * FROM details WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, id2);
           
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                this.name = rs.getString("name");
                this.id = rs.getString("id");
                this.qualifi = rs.getString("qualifi");
                this.branch = rs.getString("branch");
                this.exp = rs.getString("exp");
                this.gender = rs.getString("gender");
                this.address = rs.getString("address");
            }

        } catch (Exception e) {
            System.err.println("no user" + e.getMessage());
        }

        
    }
}
