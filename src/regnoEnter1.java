import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class regnoEnter1 extends JFrame implements ActionListener {

    private JLabel titleLabel, regLabel, logoLabel;
    private JTextField regField;
    private JButton enterButton;
    private stuSql su;

    public regnoEnter1() {
        setTitle("<< REGISTRATION ENTRY >>");
        setLayout(null);
        setBounds(550, 300, 800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // 🔹 Logo
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("img\\logo (23).png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(650, 10, 100, 100);
        add(logoLabel);

        // 🔹 Title
        titleLabel = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setBounds(150, 50, 600, 30);
        add(titleLabel);

        // 🔹 Registration Input
        regLabel = new JLabel("ENTER REG NO. >>>");
        regLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        regLabel.setBounds(200, 150, 200, 30);
        add(regLabel);

        regField = new JTextField();
        regField.setBounds(400, 150, 200, 30);
        regField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(regField);

        // 🔹 Button
        enterButton = new JButton("Enter >>");
        enterButton.setBounds(330, 250, 150, 35);
        enterButton.setBackground(Color.DARK_GRAY);
        enterButton.setForeground(Color.CYAN);
        enterButton.setFocusPainted(false);
        enterButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        enterButton.addActionListener(this);
        add(enterButton);
                setResizable(false);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterButton) {
            String regText = regField.getText().trim();

            // ✅ Validate input
            if (regText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a registration number.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                long regNo = Long.parseLong(regText);
                su = new stuSql();
                su.studetSql(regNo);
                new studet(su);
                this.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Registration Number! Please enter numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
