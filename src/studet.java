import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class studet extends JFrame {
    JLabel l1, l2, l3, l4, l6, l9, l11;
    JLabel t1, t2, t9, t6, j1, r1;
    stuSql su;

    studet(stuSql su) {
                setResizable(false);

        this.su = su;
        setTitle("Student Profile");
        setLayout(null);
        getContentPane().setBackground(new Color(245, 250, 255));

        // Title Label
        l11 = new JLabel("Welcome, " + su.name + "!");
        l11.setFont(new Font("Segoe UI", Font.BOLD, 28));
        l11.setForeground(new Color(33, 66, 99));
        l11.setBounds(230, 40, 400, 40);
        add(l11);

        // Section Border Panel for info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(null);
        infoPanel.setBounds(100, 120, 580, 420);
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new TitledBorder(new LineBorder(new Color(150, 180, 255), 2, true),
                "Student Details", TitledBorder.LEADING, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14), new Color(60, 90, 180)));
        add(infoPanel);

        // Labels
        Font lf = new Font("Segoe UI", Font.PLAIN, 16);
        Color labelColor = new Color(50, 50, 50);

        l1 = new JLabel("Name:");
        l2 = new JLabel("Reg No:");
        l3 = new JLabel("Gender:");
        l4 = new JLabel("Course & Branch:");
        l6 = new JLabel("12th Mark (%):");
        l9 = new JLabel("Address:");

        JLabel[] labels = {l1, l2, l3, l4, l6, l9};
        int y = 50;
        for (JLabel l : labels) {
            l.setFont(lf);
            l.setForeground(labelColor);
            l.setBounds(40, y, 180, 25);
            infoPanel.add(l);
            y += 55;
        }

        // Values
        t1 = new JLabel(su.name);
        t2 = new JLabel(String.valueOf(su.reg_no));
        r1 = new JLabel(su.gender);
        j1 = new JLabel(su.branch);
        t6 = new JLabel(su.mark12);
        t9 = new JLabel("<html><div style='width:250px'>" + su.address + "</div></html>"); // wrap text

        JLabel[] vals = {t1, t2, r1, j1, t6, t9};
        y = 50;
        for (JLabel t : vals) {
            t.setFont(new Font("Segoe UI", Font.BOLD, 16));
            t.setForeground(new Color(20, 60, 120));
            t.setBounds(240, y, 300, 30);
            t.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
            infoPanel.add(t);
            y += 55;
        }


        setBounds(450, 150, 800, 700);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    // Custom rounded border for button
    class RoundedBorder implements Border {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }

        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius);
        }

        public boolean isBorderOpaque() {
            return false;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

}
