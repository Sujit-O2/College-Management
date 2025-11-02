import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class sloginpage extends JFrame implements ActionListener {

    private JLabel regLabel, passLabel, logoLabel, titleLabel;
    private JTextField regField;
    private JPasswordField passField;
    private JButton loginBtn, clearBtn, backBtn;
    private stuSql su;

    public sloginpage() {
        setTitle("Student Login");
        setLayout(null);
        setBounds(600, 200, 700, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // 🔹 Logo
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("img\\logo (23).png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(10, 10, 100, 100);
        add(logoLabel);

        // 🔹 Title
        titleLabel = new JLabel("Welcome, Student of NIT");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 28));
        titleLabel.setBounds(150, 30, 600, 50);
        titleLabel.setForeground(Color.DARK_GRAY);
        add(titleLabel);

        // 🔹 Labels
        regLabel = new JLabel("REG NO:");
        regLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
        regLabel.setBounds(150, 200, 150, 30);
        add(regLabel);

        passLabel = new JLabel("PASSWORD:");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
        passLabel.setBounds(150, 260, 150, 30);
        add(passLabel);

        // 🔹 Fields
        regField = new JTextField();
        regField.setBounds(320, 200, 220, 30);
        regField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(regField);

        passField = new JPasswordField();
        passField.setBounds(320, 260, 220, 30);
        passField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(passField);

        // 🔹 Buttons
        loginBtn = new JButton("LOGIN");
        clearBtn = new JButton("CLEAR");
        backBtn = new JButton("BACK");

        JButton[] buttons = { loginBtn, clearBtn, backBtn };
        int x = 150;
        for (JButton b : buttons) {
            b.setBounds(x, 400, 120, 45);
            b.setBackground(Color.DARK_GRAY);
            b.setForeground(Color.CYAN);
            b.setFont(new Font("SansSerif", Font.BOLD, 15));
            b.setFocusPainted(false);
            add(b);
            b.addActionListener(this);
            x += 150;
        }
                setResizable(false);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == loginBtn) {
            String regText = regField.getText().trim();
            String passText = new String(passField.getPassword()).trim();

            if (regText.isEmpty() || passText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Registration Number and Password.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                long regNo = Long.parseLong(regText);
                su = new stuSql();

                boolean loginSuccess = su.stuLoginSql(regNo, passText);

                if (loginSuccess) {
                    JOptionPane.showMessageDialog(this, "Login Successful!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
                    new stubuttons(su);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Credentials! Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Registration Number must be numeric.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (src == clearBtn) {
            regField.setText("");
            passField.setText("");
        }

        else if (src == backBtn) {
            dispose();
        }
    }

}
