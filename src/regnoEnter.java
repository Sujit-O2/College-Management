import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class regnoEnter extends JFrame implements ActionListener {

    private JTextField regField;
    private JButton enterBtn;
    private stuSql su;

    public regnoEnter() {
        setTitle("Student Result - Nalanda Institute of Technology");
        setLayout(null);
        setBounds(550, 300, 800, 400);
        getContentPane().setBackground(Color.WHITE);

        // === Logo ===
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("img/logo (23).png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(650, 10, 100, 100);
        add(logoLabel);

        // === Title ===
        JLabel titleLabel = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBounds(160, 50, 500, 40);
        add(titleLabel);

        // === Subtitle ===
        JLabel enterLabel = new JLabel("Enter Registration Number:");
        enterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        enterLabel.setBounds(200, 150, 250, 30);
        add(enterLabel);

        // === Text Field ===
        regField = new JTextField();
        regField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        regField.setBounds(460, 150, 160, 30);
        regField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(regField);

        // === Button ===
        enterBtn = new JButton("ENTER →");
        enterBtn.setBounds(330, 230, 150, 40);
        enterBtn.setBackground(Color.BLACK);
        enterBtn.setForeground(Color.WHITE);
        enterBtn.setFocusPainted(false);
        enterBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        enterBtn.addActionListener(this);
        add(enterBtn);
                setResizable(false);


        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterBtn) {
            String regNo = regField.getText().trim();

            if (regNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Registration Number.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            su = new stuSql();
            su.viewMark(regNo);

            new StuMark(su, regNo);
            dispose();
        }
    }
}
