import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class stubuttons extends JFrame implements ActionListener {
    JLabel l0, l1;
    JButton b1, b2, b3, b0, ads1, d2, d3, pass1, closeBtn;
    JDialog ads, j1, pass;
    JLabel ad1, ps1, ps2;
    JPasswordField p1, p2;
    JTextArea a1;
    stuSql su;

    // ===== Constructor =====
    stubuttons(stuSql su) {
        this.su = su;

        setLayout(null);
        setTitle("Student Portal - Dashboard");
        getContentPane().setBackground(new Color(240, 248, 255));

        // ===== Header =====
        l0 = new JLabel("Nalanda Institute of Technology", SwingConstants.CENTER);
        l1 = new JLabel("Welcome, " + this.su.name, SwingConstants.CENTER);
        l0.setFont(new Font("Arial", Font.BOLD, 26));
        l1.setFont(new Font("Arial", Font.PLAIN, 20));
        l0.setForeground(new Color(0, 102, 204));
        l1.setForeground(new Color(60, 60, 60));

        // ===== Main Buttons =====
        b1 = new JButton("Check Result");
        b2 = new JButton("View Details");
        b3 = new JButton("Update Info");
        b0 = new JButton("< BACK");

        JButton[] buttons = { b1, b2, b3, b0 };
        for (JButton btn : buttons) {
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setBackground(new Color(33, 150, 243));
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            // Hover animation
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(25, 118, 210));
                }

                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(33, 150, 243));
                }
            });
        }
        b0.setBackground(new Color(200, 0, 0));

        // ===== Add Components =====
        add(l0);
        add(l1);
        add(b1);
        add(b2);
        add(b3);
        add(b0);

        l0.setBounds(120, 40, 460, 40);
        l1.setBounds(200, 120, 300, 30);
        b1.setBounds(100, 220, 160, 50);
        b2.setBounds(420, 220, 160, 50);
        b3.setBounds(260, 320, 160, 50);
        b0.setBounds(10, 10, 90, 30);

        // ===== Frame =====
        setBounds(600, 300, 700, 500);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== Button Listeners =====
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b0.addActionListener(this);

        // ===== Update Option Dialog =====
        j1 = new JDialog(this, "Update Options", true);
        j1.setLayout(null);
        j1.setSize(400, 220);
        j1.getContentPane().setBackground(Color.WHITE);
        j1.getRootPane().setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 2));
        j1.setLocationRelativeTo(this);

        JLabel updateTitle = new JLabel("What would you like to update?");
        updateTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        updateTitle.setBounds(60, 20, 300, 30);
        j1.add(updateTitle);

        d2 = new JButton("Address");
        d3 = new JButton("Password");
        closeBtn = new JButton("Close ❌");

        JButton[] dialogButtons = { d2, d3, closeBtn };
        for (JButton btn : dialogButtons) {
            btn.setBackground(new Color(0, 120, 215));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }
        closeBtn.setBackground(new Color(220, 0, 0));

        d2.setBounds(50, 80, 120, 40);
        d3.setBounds(220, 80, 120, 40);
        closeBtn.setBounds(130, 140, 120, 35);

        j1.add(d2);
        j1.add(d3);
        j1.add(closeBtn);

        d2.addActionListener(this);
        d3.addActionListener(this);
        closeBtn.addActionListener(this);

        // ===== Password Update Dialog =====
        pass = new JDialog(this, "Update Password", true);
        pass.setLayout(null);
        pass.setSize(500, 200);
        pass.getContentPane().setBackground(Color.WHITE);
        pass.setLocationRelativeTo(this);

        ps1 = new JLabel("Old Password:");
        ps2 = new JLabel("New Password:");
        p1 = new JPasswordField();
        p2 = new JPasswordField();
        pass1 = new JButton("Update");

        ps1.setBounds(100, 30, 120, 30);
        ps2.setBounds(100, 70, 120, 30);
        p1.setBounds(250, 30, 200, 30);
        p2.setBounds(250, 70, 200, 30);
        pass1.setBounds(200, 120, 100, 35);
        pass1.setBackground(new Color(0, 150, 136));
        pass1.setForeground(Color.WHITE);
        pass1.setFont(new Font("Segoe UI", Font.BOLD, 14));

        pass.add(ps1);
        pass.add(ps2);
        pass.add(p1);
        pass.add(p2);
        pass.add(pass1);

        pass1.addActionListener(this);

        // ===== Address Update Dialog =====
        ads = new JDialog(this, "Update Address", true);
        ads.setLayout(null);
        ads.setSize(500, 300);
        ads.getContentPane().setBackground(Color.WHITE);
        ads.setLocationRelativeTo(this);

        ad1 = new JLabel("Address:");
        a1 = new JTextArea();
        ads1 = new JButton("Update");

        ad1.setBounds(100, 30, 100, 30);
        a1.setBounds(250, 30, 200, 100);
        a1.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        a1.setFont(new Font("Arial", Font.PLAIN, 14));
        ads1.setBounds(200, 210, 100, 35);
        ads1.setBackground(new Color(0, 150, 136));
        ads1.setForeground(Color.WHITE);
        ads1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        setResizable(false);

        ads.add(ad1);
        ads.add(a1);
        ads.add(ads1);
        ads1.addActionListener(this);
    }

    // ===== Button Actions =====
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == b1) {
            new regnoEnter();
        } else if (src == b2) {
            new stuDetails(su);
            
        } else if (src == b3) {
            j1.setVisible(true);
        } else if (src == b0) {
            new sloginpage();
            setVisible(false);
        } else if (src == d2) {
            ads.setVisible(true);
            j1.setVisible(false);
        } else if (src == d3) {
            pass.setVisible(true);
            j1.setVisible(false);
        } else if (src == closeBtn) {
            j1.setVisible(false);
        } else if (src == pass1) {
            su.updateDetails(this.su.reg_no, new String(p2.getPassword()), "password");
            pass.setVisible(false);
            JOptionPane.showMessageDialog(this, "Password updated successfully");
        } else if (src == ads1) {
            su.updateDetails(this.su.reg_no, a1.getText(), "address");
            su.address=a1.getText();
            ads.setVisible(false);
            JOptionPane.showMessageDialog(this, "Address updated successfully");
        }
    }

}
