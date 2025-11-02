import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class stuDetails extends JFrame{

    JLabel l1, l2, l3, l4, l6, l9, l11;
    JLabel t1, t2, t9, t6, j1, r1;
    stuSql su;

    stuDetails(stuSql su) {
                setResizable(false);

        this.su = su;
        setTitle("Student Details");
        setLayout(null);
        getContentPane().setBackground(new Color(240, 247, 255)); 

        // Header Label
        l11 = new JLabel("Welcome, " + su.name + "!");
        l11.setFont(new Font("Segoe UI", Font.BOLD, 28));
        l11.setForeground(new Color(45, 85, 160));
        l11.setBounds(230, 40, 400, 40);
        add(l11);

        // Main Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(null);
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new TitledBorder(new LineBorder(new Color(100, 140, 230), 2, true),
                "Student Information", TitledBorder.LEADING, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14), new Color(45, 85, 160)));
        infoPanel.setBounds(100, 120, 600, 420);
        add(infoPanel);

        // Label setup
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

        // Data labels
        t1 = new JLabel(su.name);
        t2 = new JLabel(String.valueOf(su.reg_no));
        r1 = new JLabel(su.gender);
        j1 = new JLabel(su.branch);
        t6 = new JLabel(su.mark12);
        t9 = new JLabel("<html><div style='width:250px;'>" + su.address + "</div></html>");

        JLabel[] data = {t1, t2, r1, j1, t6, t9};
        y = 50;
        for (JLabel d : data) {
            d.setFont(new Font("Segoe UI", Font.BOLD, 16));
            d.setForeground(new Color(25, 70, 140));
            d.setBounds(240, y, 300, 30);
            d.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
            infoPanel.add(d);
            y += 55;
        }

       

        // Frame Settings
        setBounds(450, 150, 800, 700);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    }

  
