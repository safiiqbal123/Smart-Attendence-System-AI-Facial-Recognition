import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AttendanceReport extends JFrame {
    JTable table;

    public AttendanceReport() {
        setTitle("Attendance Report");
        setSize(1050, 520);
        setLocationRelativeTo(null);
        table = new JTable();
        add(new JScrollPane(table));
        loadAttendance();
        setVisible(true);
    }

    void loadAttendance() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.id, s.name, s.roll_no, s.email, s.department, s.class_name, a.date, a.time, a.status " +
                    "FROM attendance a JOIN students s ON a.student_id=s.id ORDER BY a.date DESC";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Name");
            model.addColumn("Roll No");
            model.addColumn("Email");
            model.addColumn("Department");
            model.addColumn("Class");
            model.addColumn("Date");
            model.addColumn("Time");
            model.addColumn("Status");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("class_name"),
                        rs.getDate("date"),
                        rs.getTime("time"),
                        rs.getString("status")
                });
            }

            table.setModel(model);
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
