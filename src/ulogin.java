import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ulogin extends JFrame implements ActionListener {
    JLabel userLabel, passLabel, logoLabel, titleLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton, clearButton, backButton;
    ImageIcon logoIcon;

    ulogin() {
        setTitle("User Login Portal");
        setLayout(null);
        setBounds(550, 200, 750, 600);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== Logo =====
        logoIcon = new ImageIcon(getClass().getResource("img\\logo (23).png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(30, 20, 100, 100);
        add(logoLabel);

        // ===== Title =====
        titleLabel = new JLabel("Welcome, Dear User");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));
        titleLabel.setBounds(220, 40, 400, 40);
        add(titleLabel);

        // ===== Labels =====
        userLabel = new JLabel("Examine No:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        userLabel.setBounds(170, 200, 150, 30);
        add(userLabel);

        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        passLabel.setBounds(170, 260, 150, 30);
        add(passLabel);

        // ===== Text Fields =====
        userField = new JTextField();
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userField.setBounds(340, 200, 220, 30);
        userField.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        add(userField);

        passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passField.setBounds(340, 260, 220, 30);
        passField.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        add(passField);

        // ===== Buttons =====
        loginButton = new JButton("Login");
        clearButton = new JButton("Clear");
        backButton = new JButton("Back");

        JButton[] btns = { loginButton, clearButton, backButton };
        int x = 150;
        for (JButton btn : btns) {
            btn.setBounds(x, 380, 120, 45);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            btn.setBackground(new Color(0, 102, 204));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            add(btn);
            x += 170;
            btn.addActionListener(this);
        }
        setResizable(false);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == loginButton) {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                long userId = Long.parseLong(user);
                userSql su = new userSql();

                // Validate credentials
                boolean isValid = su.userLoginSql(userId, pass);
                if (isValid) {
                    JOptionPane.showMessageDialog(this, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    new useButt(su);
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Examine No format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (src == clearButton) {
            userField.setText("");
            passField.setText("");
        }

        else if (src == backButton) {
            dispose();
        }
    }
}
