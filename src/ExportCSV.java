import javax.swing.*;
import java.io.FileWriter;
import java.sql.*;

public class ExportCSV {
    public static void export() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT s.name, s.roll_no, s.email, s.department, s.class_name, a.date, a.time, a.status " +
                    "FROM attendance a JOIN students s ON a.student_id=s.id ORDER BY a.date DESC";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            FileWriter writer = new FileWriter("attendance_report.csv");
            writer.write("Name,Roll No,Email,Department,Class,Date,Time,Status\n");

            while (rs.next()) {
                writer.write(
                        rs.getString("name") + "," +
                        rs.getString("roll_no") + "," +
                        rs.getString("email") + "," +
                        rs.getString("department") + "," +
                        rs.getString("class_name") + "," +
                        rs.getDate("date") + "," +
                        rs.getTime("time") + "," +
                        rs.getString("status") + "\n"
                );
            }

            writer.close();
            con.close();

            JOptionPane.showMessageDialog(null, "CSV exported: attendance_report.csv");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "CSV Export Error: " + ex.getMessage());
        }
    }
}
