import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewStudents extends JFrame {
    JTable table;

    public ViewStudents() {
        setTitle("View Students");
        setSize(950, 520);
        setLocationRelativeTo(null);
        table = new JTable();
        add(new JScrollPane(table));
        loadStudents();
        setVisible(true);
    }

    void loadStudents() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Name");
            model.addColumn("Roll No");
            model.addColumn("Email");
            model.addColumn("Department");
            model.addColumn("Class");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("class_name")
                });
            }

            table.setModel(model);
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
