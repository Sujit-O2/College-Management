import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class useButt extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b0;
    JLabel l0, l1;
    JDialog updateDialog, qualDialog, addressDialog, passDialog;
    JButton qualBtn, addrBtn, passBtn, qualUpdateBtn, addrUpdateBtn, passUpdateBtn;
    Choice qualificationChoice;
    JTextArea addressArea;
    JPasswordField oldPassField, newPassField;
    userSql su;

    public useButt(userSql su) {
        this.su = su;

        // 🎨 Frame setup
        setTitle("Teacher Dashboard");
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 250));

        // 🔹 Heading
        l0 = new JLabel("Nalanda Institute of Technology", SwingConstants.CENTER);
        l0.setFont(new Font("SansSerif", Font.BOLD, 26));
        l0.setForeground(new Color(200, 0, 0));
        l0.setBounds(90, 40, 520, 40);
        add(l0);

        l1 = new JLabel("Welcome, " + su.name, SwingConstants.CENTER);
        l1.setFont(new Font("SansSerif", Font.PLAIN, 18));
        l1.setBounds(180, 100, 350, 30);
        add(l1);

        // 🔹 Buttons
        b1 = new JButton("Student Result");
        b2 = new JButton("Student Details");
        b3 = new JButton("Your Details");
        b4 = new JButton("Update");
        b0 = new JButton("← BACK");

        JButton[] btns = {b1, b2, b3, b4, b0};
        for (JButton b : btns) {
            b.setFocusPainted(false);
            b.setFont(new Font("Arial", Font.BOLD, 15));
            b.setBackground(new Color(50, 50, 50));
            b.setForeground(Color.WHITE);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    b.setBackground(new Color(70, 130, 180));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (b == b0) b.setBackground(new Color(220, 20, 60));
                    else b.setBackground(new Color(50, 50, 50));
                }
            });
            add(b);
        }

        b0.setBackground(new Color(220, 20, 60));

        // 🔹 Button layout
        b1.setBounds(80, 220, 180, 50);
        b2.setBounds(440, 220, 180, 50);
        b3.setBounds(80, 320, 180, 50);
        b4.setBounds(440, 320, 180, 50);
        b0.setBounds(10, 10, 100, 25);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b0.addActionListener(this);

        // 🧩 Cool Update Dialog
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

        qualBtn = new JButton("Qualification");
        addrBtn = new JButton("Address");
        passBtn = new JButton("Password");

        JButton[] updBtns = {qualBtn, addrBtn, passBtn};
        for (JButton b : updBtns) {
            b.setFont(new Font("Arial", Font.BOLD, 15));
            b.setBackground(new Color(60, 179, 113));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
            b.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    b.setBackground(new Color(46, 139, 87));
                }
                public void mouseExited(MouseEvent e) {
                    b.setBackground(new Color(60, 179, 113));
                }
            });
            b.addActionListener(this);
            btnPanel.add(b);
        }

        updateDialog.add(updTitle, BorderLayout.NORTH);
        updateDialog.add(btnPanel, BorderLayout.CENTER);

        // 🟢 Qualification Dialog
        qualDialog = new JDialog(this, "Update Qualification", true);
        qualDialog.setLayout(null);
        qualDialog.setSize(500, 200);
        qualDialog.setLocationRelativeTo(this);
        qualDialog.getContentPane().setBackground(new Color(250, 250, 255));

        JLabel qLabel = new JLabel("Select Qualification:");
        qLabel.setBounds(60, 30, 150, 30);
        qualificationChoice = new Choice();
        qualificationChoice.add("B.Tech with M.Tech (Asst. P)");
        qualificationChoice.add("B.Sc with M.Sc (Asst. P)");
        qualificationChoice.add("MCA with M.Tech (Asst. P)");
        qualificationChoice.add("M.Tech with Ph.D (Asst. P)");
        qualificationChoice.add("M.Tech with Ph.D (Professor)");
        qualificationChoice.setBounds(220, 30, 220, 25);

        qualUpdateBtn = new JButton("Update");
        qualUpdateBtn.setBounds(200, 100, 100, 35);
        qualUpdateBtn.setBackground(new Color(100, 149, 237));
        qualUpdateBtn.setForeground(Color.WHITE);
        qualUpdateBtn.setFocusPainted(false);
        qualUpdateBtn.addActionListener(this);

        qualDialog.add(qLabel);
        qualDialog.add(qualificationChoice);
        qualDialog.add(qualUpdateBtn);

        // 🟢 Address Dialog
        addressDialog = new JDialog(this, "Update Address", true);
        addressDialog.setLayout(null);
        addressDialog.setSize(500, 300);
        addressDialog.setLocationRelativeTo(this);
        addressDialog.getContentPane().setBackground(new Color(250, 250, 255));

        JLabel aLabel = new JLabel("New Address:");
        aLabel.setBounds(60, 30, 150, 30);
        addressArea = new JTextArea();
        addressArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        addressArea.setBounds(200, 30, 250, 120);

        addrUpdateBtn = new JButton("Update");
        addrUpdateBtn.setBounds(200, 180, 100, 35);
        addrUpdateBtn.setBackground(new Color(100, 149, 237));
        addrUpdateBtn.setForeground(Color.WHITE);
        addrUpdateBtn.setFocusPainted(false);
        addrUpdateBtn.addActionListener(this);

        addressDialog.add(aLabel);
        addressDialog.add(addressArea);
        addressDialog.add(addrUpdateBtn);

        // 🟢 Password Dialog
        passDialog = new JDialog(this, "Change Password", true);
        passDialog.setLayout(null);
        passDialog.setSize(500, 250);
        passDialog.setLocationRelativeTo(this);
        passDialog.getContentPane().setBackground(new Color(250, 250, 255));

        JLabel oldL = new JLabel("Old Password:");
        JLabel newL = new JLabel("New Password:");
        oldL.setBounds(60, 40, 150, 30);
        newL.setBounds(60, 80, 150, 30);
        oldPassField = new JPasswordField();
        newPassField = new JPasswordField();
        oldPassField.setBounds(220, 40, 200, 25);
        newPassField.setBounds(220, 80, 200, 25);

        passUpdateBtn = new JButton("Update");
        passUpdateBtn.setBounds(200, 130, 100, 35);
        passUpdateBtn.setBackground(new Color(100, 149, 237));
        passUpdateBtn.setForeground(Color.WHITE);
        passUpdateBtn.setFocusPainted(false);
        passUpdateBtn.addActionListener(this);
        setResizable(false);

        passDialog.add(oldL);
        passDialog.add(newL);
        passDialog.add(oldPassField);
        passDialog.add(newPassField);
        passDialog.add(passUpdateBtn);

        // ✅ Frame setup
        setBounds(600, 250, 700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // 🔹 Main Buttons
        if (src == b1) new regnoEnter();
        if (src == b2) new regnoEnter1();
        if (src == b3) { new userDetails(su);}
        if (src == b4) updateDialog.setVisible(true);
        if (src == b0) { new ulogin(); dispose(); }

        // 🔹 Update Options
        if (src == qualBtn) { qualDialog.setVisible(true); updateDialog.dispose(); }
        if (src == addrBtn) { addressDialog.setVisible(true); updateDialog.dispose(); }
        if (src == passBtn) { passDialog.setVisible(true); updateDialog.dispose(); }

        // 🔹 Qualification update
        if (src == qualUpdateBtn) {
            su.userUpdateSql(su.id, qualificationChoice.getSelectedItem(), "qualification");
            su.qualifi=qualificationChoice.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Qualification updated successfully!");
            qualDialog.dispose();
        }

        // 🔹 Address update
        if (src == addrUpdateBtn) {
            su.userUpdateSql(su.id, addressArea.getText(), "address");
            su.address=addressArea.getText();
            JOptionPane.showMessageDialog(this, "Address updated successfully!");
            addressDialog.dispose();
        }

        // 🔹 Password update
        if (src == passUpdateBtn) {
            su.userUpdateSql(su.id, new String(newPassField.getPassword()), "password");
            JOptionPane.showMessageDialog(this, "Password changed successfully!");
            passDialog.dispose();
        }
    }

}
