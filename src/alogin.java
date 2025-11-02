import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class alogin extends JFrame implements ActionListener {

    private JTextField idField;
    private JPasswordField passField;
    private JButton loginBtn, clearBtn, backBtn;

    public alogin() {
        setTitle("Admin Login - Nalanda Institute of Technology");
        setLayout(null);
        setBounds(600, 200, 700, 600);
        getContentPane().setBackground(Color.WHITE);

        // --- Logo ---
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("img/logo (23).png"));
        Image scaled = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaled));
        logoLabel.setBounds(10, 10, 100, 100);
        add(logoLabel);

        // --- Header ---
        JLabel header = new JLabel("Welcome Admin");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(Color.RED);
        header.setBounds(230, 40, 400, 40);
        add(header);

        // --- Labels ---
        JLabel idLabel = new JLabel("EXMI NO:");
        JLabel passLabel = new JLabel("PASSWORD:");
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        idLabel.setBounds(170, 200, 150, 30);
        passLabel.setBounds(170, 250, 150, 30);
        add(idLabel);
        add(passLabel);

        // --- Fields ---
        idField = new JTextField();
        passField = new JPasswordField();
        idField.setBounds(350, 200, 200, 30);
        passField.setBounds(350, 250, 200, 30);
        idField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        passField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(idField);
        add(passField);

        // --- Buttons ---
        loginBtn = createButton("LOGIN");
        clearBtn = createButton("CLEAR");
        backBtn = createButton("BACK");

        loginBtn.setBounds(150, 400, 120, 45);
        clearBtn.setBounds(300, 400, 120, 45);
        backBtn.setBounds(450, 400, 120, 45);

        add(loginBtn);
        add(clearBtn);
        add(backBtn);

        // --- Listeners ---
        loginBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
                setResizable(false);


        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == loginBtn) {
            handleLogin();
        } else if (src == clearBtn) {
            idField.setText("");
            passField.setText("");
        } else if (src == backBtn) {
            dispose();
        }
    }

    private void handleLogin() {
        try {
            String idText = idField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (idText.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both ID and Password.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            long id = Long.parseLong(idText);

            adminSql su = new adminSql();
            su.adminLoginSql(id, password);

            if (su.name != null) {
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + su.name);
                new adminButton(su);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or Password!", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
