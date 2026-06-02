import javax.swing.*;
import java.awt.*;

public class DashboardPage extends JFrame {
    public DashboardPage() {
        setTitle("Smart Attendance System - Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Style.BG);

        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 290, 700);
        sidebar.setBackground(Style.BLUE);
        sidebar.setLayout(null);
        add(sidebar);

        JLabel logo = new JLabel("Smart Attendance");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);
        logo.setBounds(30, 35, 240, 40);
        sidebar.add(logo);

        JLabel small = new JLabel("Management System");
        small.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        small.setForeground(new Color(235, 245, 255));
        small.setBounds(33, 72, 220, 25);
        sidebar.add(small);

        JButton register = Style.sideButton("Register Student + Face", 130);
        JButton attendance = Style.sideButton("Start Face Attendance", 195);
        JButton viewStudents = Style.sideButton("View Students", 260);
        JButton report = Style.sideButton("Attendance Report", 325);
        JButton export = Style.sideButton("Export CSV", 390);
        JButton email = Style.sideButton("Low Attendance Emails", 455);
        JButton logout = Style.sideButton("Logout", 560);

        sidebar.add(register);
        sidebar.add(attendance);
        sidebar.add(viewStudents);
        sidebar.add(report);
        sidebar.add(export);
        sidebar.add(email);
        sidebar.add(logout);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title.setForeground(Style.DARK);
        title.setBounds(350, 70, 350, 55);
        add(title);

        JLabel desc = new JLabel("Register students, capture face images, and mark attendance with webcam.");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        desc.setForeground(Color.GRAY);
        desc.setBounds(352, 125, 680, 30);
        add(desc);

        add(card("1", "Register student and capture face samples using webcam.", 350, 210));
        add(card("2", "Start webcam attendance and save status in MySQL.", 600, 210));
        add(card("3", "Export reports and send low attendance alerts.", 850, 210));

        register.addActionListener(e -> new RegisterStudent());
        attendance.addActionListener(e -> FaceAttendance.startAttendance());
        viewStudents.addActionListener(e -> new ViewStudents());
        report.addActionListener(e -> new AttendanceReport());
        export.addActionListener(e -> ExportCSV.export());
        email.addActionListener(e -> EmailAlert.sendLowAttendanceEmails());
        logout.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        setVisible(true);
    }

    JPanel card(String number, String text, int x, int y) {
        JPanel p = new JPanel();
        p.setBounds(x, y, 210, 150);
        p.setBackground(Color.WHITE);
        p.setLayout(null);
        p.setBorder(BorderFactory.createLineBorder(new Color(225, 225, 225)));

        JLabel n = new JLabel(number);
        n.setFont(new Font("Segoe UI", Font.BOLD, 40));
        n.setForeground(Style.BLUE);
        n.setBounds(25, 20, 60, 50);
        p.add(n);

        JLabel t = new JLabel("<html>" + text + "</html>");
        t.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        t.setForeground(Color.GRAY);
        t.setBounds(25, 75, 160, 60);
        p.add(t);

        return p;
    }
}
