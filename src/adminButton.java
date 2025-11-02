import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class adminButton extends JFrame implements ActionListener {

    private JButton studentResultBtn, studentDetailsBtn, teacherDetailsBtn, yourDetailsBtn, updateBtn, backBtn;
    private JLabel titleLabel, welcomeLabel;
    private adminSql adminData;

    // Dialogs
    private JDialog updateDialog, expDialog, addrDialog, passDialog;
    private JButton expBtn, addrBtn, passBtn, expUpdateBtn, addrUpdateBtn, passUpdateBtn;
    private Choice expChoice;
    private JTextArea addressArea;
    private JPasswordField oldPassField, newPassField;

    public adminButton(adminSql adminData) {
        this.adminData = adminData;
        setupFrame();
        setupMainUI();
        setupUpdateDialogs();
    }

    /** === Frame Setup === */
    private void setupFrame() {
                setResizable(false);

        setTitle("Admin Dashboard - Nalanda Institute of Technology");
        setBounds(600, 300, 700, 600);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 250));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    /** === Main UI Setup === */
    private void setupMainUI() {
        titleLabel = new JLabel("Nalanda Institute of Technology", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        titleLabel.setForeground(new Color(200, 0, 0));
        titleLabel.setBounds(100, 40, 500, 40);

        welcomeLabel = new JLabel("Welcome, " + adminData.name, SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
        welcomeLabel.setBounds(200, 110, 300, 30);

        studentResultBtn = createButton("Student Result", 80, 220);
        studentDetailsBtn = createButton("Student Details", 440, 220);
        teacherDetailsBtn = createButton("Teacher Details", 80, 320);
        yourDetailsBtn = createButton("Your Details", 440, 320);
        updateBtn = createButton("Update Info", 260, 420);

        backBtn = new JButton("← BACK");
        backBtn.setBounds(10, 10, 100, 25);
        backBtn.setBackground(new Color(220, 20, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(this);

        add(titleLabel);
        add(welcomeLabel);
        add(studentResultBtn);
        add(studentDetailsBtn);
        add(teacherDetailsBtn);
        add(yourDetailsBtn);
        add(updateBtn);
        add(backBtn);
    }

    /** === Helper for Creating Buttons === */
    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 180, 50);
        btn.setBackground(Color.DARK_GRAY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(70, 130, 180));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(Color.DARK_GRAY);
            }
        });
        btn.addActionListener(this);
        return btn;
    }

    /** === Cool Update Dialog === */
    private void setupUpdateDialogs() {
        updateDialog = new JDialog(this, "Select Update Option", true);
        updateDialog.setLayout(new BorderLayout());
        updateDialog.setSize(400, 250);
        updateDialog.setLocationRelativeTo(this);
        updateDialog.getContentPane().setBackground(new Color(250, 250, 255));

        JLabel updTitle = new JLabel("Choose an Option to Update", SwingConstants.CENTER);
        updTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        updTitle.setForeground(new Color(70, 70, 70));
        updTitle.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        btnPanel.setBackground(new Color(250, 250, 255));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        expBtn = createStyledDialogButton("Experience");
        addrBtn = createStyledDialogButton("Address");
        passBtn = createStyledDialogButton("Password");

        for (JButton b : new JButton[]{expBtn, addrBtn, passBtn}) btnPanel.add(b);

        updateDialog.add(updTitle, BorderLayout.NORTH);
        updateDialog.add(btnPanel, BorderLayout.CENTER);

        // === Experience Dialog ===
        expDialog = createDialog("Update Experience", 500, 200);
        JLabel expLabel = new JLabel("Select Experience:");
        expLabel.setBounds(60, 30, 150, 30);
        expChoice = new Choice();
        expChoice.add("5-10 years");
        expChoice.add("10-20 years");
        expChoice.add("20+ years");
        expChoice.setBounds(220, 30, 180, 25);

        expUpdateBtn = createConfirmButton("Update");
        expUpdateBtn.setBounds(200, 100, 100, 35);
        expUpdateBtn.addActionListener(e -> {
            
            adminData.adminUpdateSql(adminData.id, expChoice.getSelectedItem(), "exp");
            adminData.exp=expChoice.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Experience updated successfully!");
            expDialog.dispose();
        });

        expDialog.add(expLabel);
        expDialog.add(expChoice);
        expDialog.add(expUpdateBtn);

        // === Address Dialog ===
        addrDialog = createDialog("Update Address", 500, 300);
        JLabel addrLabel = new JLabel("New Address:");
        addrLabel.setBounds(60, 30, 150, 30);
        addressArea = new JTextArea();
        addressArea.setBounds(200, 30, 250, 120);
        addressArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        addrUpdateBtn = createConfirmButton("Update");
        addrUpdateBtn.setBounds(200, 180, 100, 35);
        addrUpdateBtn.addActionListener(e -> {
            
            adminData.adminUpdateSql(adminData.id, addressArea.getText(), "address");
            adminData.address=addressArea.getText();
            JOptionPane.showMessageDialog(this, "Address updated successfully!");
            addrDialog.dispose();
        });

        addrDialog.add(addrLabel);
        addrDialog.add(addressArea);
        addrDialog.add(addrUpdateBtn);

        // === Password Dialog ===
        passDialog = createDialog("Update Password", 500, 250);
        JLabel oldLabel = new JLabel("Old Password:");
        JLabel newLabel = new JLabel("New Password:");
        oldLabel.setBounds(60, 40, 150, 30);
        newLabel.setBounds(60, 80, 150, 30);
        oldPassField = new JPasswordField();
        newPassField = new JPasswordField();
        oldPassField.setBounds(220, 40, 200, 25);
        newPassField.setBounds(220, 80, 200, 25);
        passUpdateBtn = createConfirmButton("Update");
        passUpdateBtn.setBounds(200, 130, 100, 35);
        passUpdateBtn.addActionListener(e -> {
            
            adminData.adminUpdateSql(adminData.id, new String(newPassField.getPassword()), "password");
            JOptionPane.showMessageDialog(this, "Password updated successfully!");
            passDialog.dispose();
        });

        passDialog.add(oldLabel);
        passDialog.add(newLabel);
        passDialog.add(oldPassField);
        passDialog.add(newPassField);
        passDialog.add(passUpdateBtn);
    }

    /** === Styled Buttons for Dialogs === */
    private JButton createStyledDialogButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(60, 179, 113));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(46, 139, 87));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(60, 179, 113));
            }
        });
        btn.addActionListener(this);
        return btn;
    }

    private JButton createConfirmButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(100, 149, 237));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JDialog createDialog(String title, int w, int h) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setLayout(null);
        dialog.setSize(w, h);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(new Color(250, 250, 255));
        return dialog;
    }

    /** === Button Click Handling === */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == studentResultBtn) new regnoEnter();
        else if (src == studentDetailsBtn) new regnoEnter1();
        else if (src == teacherDetailsBtn) new TeacDelId();
        else if (src == yourDetailsBtn) {
            new admiDetails(adminData);
            
        } else if (src == updateBtn) updateDialog.setVisible(true);
        else if (src == backBtn) {
            new alogin();
            dispose();
        } else if (src == expBtn) {
            expDialog.setVisible(true);
            updateDialog.dispose();
        } else if (src == addrBtn) {
            addrDialog.setVisible(true);
            updateDialog.dispose();
        } else if (src == passBtn) {
            passDialog.setVisible(true);
            updateDialog.dispose();
        }
    }

}
