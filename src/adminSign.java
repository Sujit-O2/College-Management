import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class adminSign extends JFrame implements ActionListener {

    private JTextField nameField, idField;
    private JPasswordField passField, rePassField;
    private Choice postChoice, expChoice, genderChoice;
    private JTextArea addressArea;
    private JButton backBtn, submitBtn, clearBtn, loginBtn;

    public adminSign() {
        setTitle("Admin Signup - Nalanda Institute of Technology");
        setBounds(450, 80, 900, 900);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // --- HEADER ---
        JLabel header = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(Color.RED);
        header.setBounds(220, 40, 600, 40);
        add(header);

        // --- LOGO ---
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("img/logo (23).png"));
        Image logoScaled = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoScaled));
        logoLabel.setBounds(730, 5, 150, 150);
        add(logoLabel);


        // --- LABELS ---
        String[] labelsText = {
                "NAME :", "ID :", "YOUR POST :", "EXP :", "GENDER :",
                "ADDRESS (with contact no.):", "Password :", "Re-enter Password :"
        };
        int[] labelY = {120, 170, 220, 270, 320, 370, 520, 570};

        JLabel[] labels = new JLabel[labelsText.length];
        for (int i = 0; i < labelsText.length; i++) {
            labels[i] = new JLabel(labelsText[i]);
            labels[i].setFont(new Font("Segoe UI", Font.PLAIN, 16));
            labels[i].setBounds(200, labelY[i], 230, 30);
            add(labels[i]);
        }


        // --- INPUT FIELDS ---
        nameField = new JTextField();
        idField = new JTextField();
        passField = new JPasswordField();
        rePassField = new JPasswordField();
        addressArea = new JTextArea();

        postChoice = new Choice();
        postChoice.add("Account Section");
        postChoice.add("Teachers");
        postChoice.add("Examination Members");

        expChoice = new Choice();
        expChoice.add("5-10 years");
        expChoice.add("10-20 years");
        expChoice.add("20+ years");

        genderChoice = new Choice();
        genderChoice.add("MALE");
        genderChoice.add("FEMALE");

        // align inputs to labels properly

        nameField.setBounds(450, 120, 250, 30);
        idField.setBounds(450, 170, 250, 30);
        postChoice.setBounds(450, 220, 250, 30);
        expChoice.setBounds(450, 270, 250, 30);
        genderChoice.setBounds(450, 320, 250, 30);
        addressArea.setBounds(450, 370, 250, 100);
        addressArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));


        // password alignment improved
        passField.setBounds(450, 520, 250, 30);
        rePassField.setBounds(450, 570, 250, 30);

        add(nameField);
        add(idField);
        add(postChoice);
        add(expChoice);
        add(genderChoice);
        add(addressArea);
        add(passField);
        add(rePassField);

        // --- BUTTONS ---
        backBtn = createButton("BACK");
        submitBtn = createButton("SUBMIT");
        clearBtn = createButton("CLEAR");
        loginBtn = createButton("LOGIN");

        backBtn.setBounds(250, 660, 120, 35);
        submitBtn.setBounds(400, 660, 120, 35);
        clearBtn.setBounds(550, 660, 120, 35);
        loginBtn.setBounds(520, 710, 120, 25);
        setResizable(false);

        add(backBtn);
        add(submitBtn);
        add(clearBtn);
        add(loginBtn);

        JLabel loginText = new JLabel("Already have an account?");
        loginText.setBounds(320, 710, 200, 25);
        add(loginText);

        // --- EVENT HANDLERS ---
        backBtn.addActionListener(this);
        submitBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        loginBtn.addActionListener(this);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == backBtn) {
            dispose();
        }
        else if (src == submitBtn) {
            String pass = new String(passField.getPassword());
            String rePass = new String(rePassField.getPassword());

            if (pass.equals(rePass)) {
                try {
                    adminSql admin = new adminSql();
                    admin.adminSignupSql(
                            nameField.getText(),
                            Long.parseLong(idField.getText()),
                            postChoice.getSelectedItem(),
                            expChoice.getSelectedItem(),
                            genderChoice.getSelectedItem(),
                            addressArea.getText(),
                            pass
                    );
                    JOptionPane.showMessageDialog(this, "Admin Registered Successfully!");
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (src == clearBtn) {
            nameField.setText("");
            idField.setText("");
            addressArea.setText("");
            passField.setText("");
            rePassField.setText("");
        }
        else if (src == loginBtn) {
            new alogin();
            dispose();
        }
    }

}
