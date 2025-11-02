import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class sSigninpage extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4, l6, l7, l8, l9, l11;
    JTextField t1, t2, t6;
    JPasswordField p1, p2;
    Choice j1;
    JButton b1, b2;
    JRadioButton r1, r2;
    JTextArea t9;
    ButtonGroup genderGroup;

    sSigninpage() {
        setLayout(null);
        setTitle("Student Sign-Up Page");
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== Title =====
        l11 = new JLabel("Student Registration");
        l11.setFont(new Font("Arial", Font.BOLD, 26));
        l11.setForeground(new Color(0, 102, 204));
        l11.setBounds(250, 20, 400, 40);

        // ===== Labels =====
        l1 = new JLabel("Name:");
        l2 = new JLabel("Reg No:");
        l3 = new JLabel("Gender:");
        l4 = new JLabel("Course & Branch:");
        l6 = new JLabel("12th Mark (%):");
        l7 = new JLabel("Password:");
        l8 = new JLabel("Re-enter Password:");
        l9 = new JLabel("Address:");

        JLabel[] labels = { l1, l2, l3, l4, l6, l7, l8, l9 };
        for (JLabel lbl : labels) {
            lbl.setFont(new Font("Arial", Font.PLAIN, 16));
        }

        // ===== Fields =====
        t1 = new JTextField();
        t2 = new JTextField();
        t6 = new JTextField();
        p1 = new JPasswordField();
        p2 = new JPasswordField();

        j1 = new Choice();
        j1.add("B.TECH - CSE");
        j1.add("B.TECH - CST");
        j1.add("B.TECH - CE");
        j1.add("B.TECH - ME");
        j1.add("B.TECH - EE");
        j1.add("M.TECH - CSE");
        j1.add("M.TECH - CST");
        j1.add("M.TECH - THERMAL");
        j1.add("MBA");
        j1.add("MCA");
        j1.add("MAC");

        // ===== Gender =====
        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);
        r1.setBackground(new Color(245, 245, 245));
        r2.setBackground(new Color(245, 245, 245));

        // ===== Address TextArea =====
        t9 = new JTextArea();
        t9.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        t9.setFont(new Font("Arial", Font.PLAIN, 14));
        t9.setLineWrap(true);
        t9.setWrapStyleWord(true);

        // ===== Buttons =====
        b1 = new JButton("← Back");
        b2 = new JButton("Submit");

        JButton[] buttons = { b1, b2 };
        for (JButton btn : buttons) {
            btn.setBackground(new Color(0, 120, 215));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 15));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setOpaque(true);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            // Hover effect
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(0, 90, 180));
                }
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(0, 120, 215));
                }
            });
        }
        b1.setBackground(new Color(200, 0, 0));

        // ===== Set Bounds =====
        int labelX = 100, fieldX = 400, width = 200, height = 25;
        l1.setBounds(labelX, 100, 200, height);
        t1.setBounds(fieldX, 100, width, height);

        l2.setBounds(labelX, 160, 200, height);
        t2.setBounds(fieldX, 160, width, height);

        l3.setBounds(labelX, 220, 200, height);
        r1.setBounds(fieldX, 220, 80, height);
        r2.setBounds(fieldX + 100, 220, 100, height);

        l4.setBounds(labelX, 280, 200, height);
        j1.setBounds(fieldX, 280, width, height);

        l6.setBounds(labelX, 340, 200, height);
        t6.setBounds(fieldX, 340, width, height);

        l7.setBounds(labelX, 400, 200, height);
        p1.setBounds(fieldX, 400, width, height);

        l8.setBounds(labelX, 460, 200, height);
        p2.setBounds(fieldX, 460, width, height);

        l9.setBounds(labelX, 520, 200, height);
        t9.setBounds(fieldX, 520, width, 80);

        b1.setBounds(250, 650, 120, 35);
        b2.setBounds(450, 650, 120, 35);

        // ===== Add Components =====
        add(l11);
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(r1); add(r2);
        add(l4); add(j1);
        add(l6); add(t6);
        add(l7); add(p1);
        add(l8); add(p2);
        add(l9); add(t9);
        add(b1); add(b2);

        // ===== Frame Settings =====
        setBounds(500, 150, 800, 800);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        b1.addActionListener(this);
        b2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            setVisible(false);
        } else if (e.getSource() == b2) {
            String name = t1.getText();
            String reg = t2.getText();
            String marks = t6.getText();
            String pass = new String(p1.getPassword());
            String repass = new String(p2.getPassword());
            String address = t9.getText();
            String gender = r1.isSelected() ? "Male" : (r2.isSelected() ? "Female" : "");

            // Validation
            if (name.isEmpty() || reg.isEmpty() || marks.isEmpty() || pass.isEmpty() || repass.isEmpty() || address.isEmpty() || gender.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!pass.equals(repass)) {
                JOptionPane.showMessageDialog(this, "❌ Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                long regNo = Long.parseLong(reg);
                float mark = Float.parseFloat(marks);
                stuSql su = new stuSql();
                su.stuSignupSql(name, regNo, gender, j1.getSelectedItem(), mark, pass, address);
                JOptionPane.showMessageDialog(this, "✅ Registration successful!");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠ Please enter valid numeric values for Reg No and Marks!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

}
