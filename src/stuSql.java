import java.sql.*;

public class stuSql {

    private static final String URL = "jdbc:mysql://localhost/student";
    private static final String USER = "root";
    private static final String PASS = "tAPASWINI";

    public String reg_no, name, gender, branch, address, mark12;
    public float mark1, mark2, mark3, mark4, mark5, mark6, mark7, mark8;

    // ✅ Reusable Connection Method
    private Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // ✅ Student Login
    public boolean stuLoginSql(long reg_no, String pass) {
        String sql = "SELECT * FROM details WHERE reg_no = ? AND pass = ?";
        try (Connection cc = connect();
             PreparedStatement ps = cc.prepareStatement(sql)) {

            ps.setLong(1, reg_no);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                mapStudentDetails(rs);
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Fetch student details by reg_no
    public void studetSql(long reg_no) {
        String sql = "SELECT * FROM details WHERE reg_no = ?";
        try (Connection cc = connect();
             PreparedStatement ps = cc.prepareStatement(sql)) {

            ps.setLong(1, reg_no);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) mapStudentDetails(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Helper to Map Student Details
    private void mapStudentDetails(ResultSet rs) throws SQLException {
        this.name = rs.getString("name");
        this.reg_no = rs.getString("reg_no");
        this.gender = rs.getString("gender");
        this.branch = rs.getString("course_branch");
        this.mark12 = String.valueOf(rs.getFloat("mark12"));
        this.address = rs.getString("address");
    }

    // ✅ Student Signup
    public void stuSignupSql(String name, long reg_no, String gender,
                             String branch, float mark12, String pass, String address) {
        String insertDetails = "INSERT INTO details(name, reg_no, gender,course_branch , mark12, pass, address) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String insertMarks = "INSERT INTO result(REG, mark1, mark2, mark3, mark4, mark5, mark6, mark7, mark8) VALUES (?,0,0,0,0,0,0,0,0)";

        try (Connection cc = connect();
             PreparedStatement ps1 = cc.prepareStatement(insertDetails);
             PreparedStatement ps2 = cc.prepareStatement(insertMarks)) {

            ps1.setString(1, name);
            ps1.setLong(2, reg_no);
            ps1.setString(3, gender);
            ps1.setString(4, branch);
            ps1.setFloat(5, mark12);
            ps1.setString(6, pass);
            ps1.setString(7, address);
            ps1.executeUpdate();

            ps2.setLong(1, reg_no);
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Fetch Marks
    public void viewMark(String reg_no) {
        String sql = "SELECT * FROM result WHERE REG = ?";
        try (Connection cc = connect();
             PreparedStatement ps = cc.prepareStatement(sql)) {

            ps.setString(1, reg_no);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                mark1 = rs.getFloat("mark1");
                mark2 = rs.getFloat("mark2");
                mark3 = rs.getFloat("mark3");
                mark4 = rs.getFloat("mark4");
                mark5 = rs.getFloat("mark5");
                mark6 = rs.getFloat("mark6");
                mark7 = rs.getFloat("mark7");
                mark8 = rs.getFloat("mark8");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Update specific mark safely
    public void markUpdate(String markColumn, float score, String reg_no) {
        // Prevent SQL injection by validating column name manually
        if (!markColumn.matches("mark[1-8]")) {
            throw new IllegalArgumentException("Invalid column name: " + markColumn);
        }

        String sql = "UPDATE result SET " + markColumn + " = ? WHERE REG = ?";
        try (Connection cc = connect();
             PreparedStatement ps = cc.prepareStatement(sql)) {

            ps.setFloat(1, score);
            ps.setString(2, reg_no);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Update password or address
    public void updateDetails(String reg_no, String value, String type) {
        String sql;
        if (type.equalsIgnoreCase("password")) {
            sql = "UPDATE details SET pass = ? WHERE reg_no = ?";
        } else if (type.equalsIgnoreCase("address")) {
            sql = "UPDATE details SET address = ? WHERE reg_no = ?";
        } else {
            throw new IllegalArgumentException("Invalid update type: " + type);
        }

        try (Connection cc = connect();
             PreparedStatement ps = cc.prepareStatement(sql)) {

            ps.setString(1, value);
            ps.setString(2, reg_no);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
