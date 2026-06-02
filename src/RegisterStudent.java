import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterStudent extends JFrame {
    JTextField nameField, rollField, emailField, departmentField, classField;

    public RegisterStudent() {
        setTitle("Register Student");
        setSize(760, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("Register Student");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(Style.DARK);
        title.setBounds(230, 35, 330, 45);
        add(title);

        nameField = input("Student Name", 125);
        rollField = input("Roll Number", 200);
        emailField = input("Email Address", 275);
        departmentField = input("Department", 350);
        classField = input("Class Name", 425);

        JButton save = Style.blueButton("SAVE + CAPTURE FACE");
        save.setBounds(245, 530, 270, 45);
        add(save);

        save.addActionListener(e -> saveStudent());

        setVisible(true);
    }

    JTextField input(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(90, y, 180, 30);
        l.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(l);

        JTextField f = Style.field(285, y);
        add(f);
        return f;
    }

    void saveStudent() {
        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String email = emailField.getText().trim();
        String department = departmentField.getText().trim();
        String className = classField.getText().trim();

        if (name.isEmpty() || roll.isEmpty() || email.isEmpty() || department.isEmpty() || className.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO students(name, roll_no, email, department, class_name, face_folder) VALUES(?,?,?,?,?,?)"
            );

            pst.setString(1, name);
            pst.setString(2, roll);
            pst.setString(3, email);
            pst.setString(4, department);
            pst.setString(5, className);
            pst.setString(6, "dataset/" + roll);

            pst.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Student saved. Webcam will open for face capture.");
            FaceCapture.captureFaceImages(roll);
            dispose();

        } catch (SQLIntegrityConstraintViolationException duplicate) {
            JOptionPane.showMessageDialog(this, "This roll number already exists. Use a new roll number.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Save Error: " + ex.getMessage());
        }
    }
}
