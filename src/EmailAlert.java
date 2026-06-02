import javax.swing.*;
import java.sql.*;
import java.time.LocalDate;

public class EmailAlert {
    public static void sendLowAttendanceEmails() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT s.id, s.name, s.roll_no, s.email, COUNT(a.id) AS present_days " +
                    "FROM students s LEFT JOIN attendance a ON s.id=a.student_id " +
                    "GROUP BY s.id, s.name, s.roll_no, s.email";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            int alerts = 0;

            while (rs.next()) {
                int studentId = rs.getInt("id");
                int presentDays = rs.getInt("present_days");
                int totalClasses = 30;
                double percentage = (presentDays * 100.0) / totalClasses;

                if (percentage < 70 && !alreadySentToday(con, studentId)) {
                    saveAlert(con, studentId);
                    alerts++;
                    System.out.println("Low Attendance Alert: " + rs.getString("email") +
                            " | " + String.format("%.2f", percentage) + "%");
                }
            }

            con.close();
            JOptionPane.showMessageDialog(null, alerts + " low attendance alert(s) saved. Console shows emails.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Email Alert Error: " + ex.getMessage());
        }
    }

    static boolean alreadySentToday(Connection con, int studentId) throws Exception {
        PreparedStatement pst = con.prepareStatement(
                "SELECT id FROM email_alerts WHERE student_id=? AND alert_date=?"
        );
        pst.setInt(1, studentId);
        pst.setString(2, LocalDate.now().toString());

        ResultSet rs = pst.executeQuery();
        return rs.next();
    }

    static void saveAlert(Connection con, int studentId) throws Exception {
        PreparedStatement pst = con.prepareStatement(
                "INSERT INTO email_alerts(student_id, alert_date) VALUES(?,?)"
        );
        pst.setInt(1, studentId);
        pst.setString(2, LocalDate.now().toString());
        pst.executeUpdate();
    }
}
