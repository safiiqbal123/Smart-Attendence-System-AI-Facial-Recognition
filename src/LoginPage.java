import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;

    public LoginPage() {
        setTitle("Smart Attendance System - Login");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        JPanel left = new JPanel();
        left.setBounds(0, 0, 360, 560);
        left.setBackground(Style.BLUE);
        left.setLayout(null);
        add(left);

        JLabel logo = new JLabel("<html>Smart<br>Attendance</html>");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 42));
        logo.setForeground(Color.WHITE);
        logo.setBounds(55, 145, 280, 130);
        left.add(logo);

        JLabel slogan = new JLabel("Face Recognition System");
        slogan.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        slogan.setForeground(new Color(235, 245, 255));
        slogan.setBounds(58, 290, 270, 30);
        left.add(slogan);

        JPanel right = new JPanel();
        right.setBounds(360, 0, 540, 560);
        right.setBackground(Color.WHITE);
        right.setLayout(null);
        add(right);

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Style.DARK);
        title.setBounds(90, 80, 330, 45);
        right.add(title);

        JLabel subtitle = new JLabel("Login to continue");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(92, 125, 250, 30);
        right.add(subtitle);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(90, 190, 200, 25);
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        right.add(userLabel);

        usernameField = Style.field(90, 220);
        right.add(usernameField);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(90, 285, 200, 25);
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        right.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(90, 315, 360, 42);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        right.add(passwordField);

        JButton loginButton = Style.blueButton("LOGIN");
        loginButton.setBounds(90, 395, 360, 45);
        right.add(loginButton);

        JLabel hint = new JLabel("Default: admin / admin123");
        hint.setForeground(Color.GRAY);
        hint.setBounds(200, 455, 250, 25);
        right.add(hint);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    void login() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM admins WHERE username=? AND password=?"
            );
            pst.setString(1, usernameField.getText().trim());
            pst.setString(2, String.valueOf(passwordField.getPassword()).trim());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                new DashboardPage();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password");
            }

            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
