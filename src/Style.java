import javax.swing.*;
import java.awt.*;

public class Style {
    public static final Color BLUE = new Color(0, 120, 215);
    public static final Color BG = new Color(245, 247, 250);
    public static final Color DARK = new Color(35, 35, 35);

    public static JButton blueButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(BLUE);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton sideButton(String text, int y) {
        JButton b = new JButton(text);
        b.setBounds(30, y, 230, 45);
        b.setBackground(Color.WHITE);
        b.setForeground(BLUE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JTextField field(int x, int y) {
        JTextField f = new JTextField();
        f.setBounds(x, y, 360, 42);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return f;
    }
}
