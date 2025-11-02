import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TeacDelId extends JFrame implements ActionListener {
    private JLabel titleLabel, idLabel, logoLabel;
    private JTextField idField;
    private JButton enterButton;
    private ImageIcon logoIcon;

    public TeacDelId() {
        setTitle("Teacher ID Portal");
        setLayout(null);
        setBounds(550, 300, 800, 400);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Logo setup
        logoIcon = new ImageIcon(getClass().getResource("img\\logo (23).png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        logoIcon.setImage(scaledLogo);
        logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(660, 20, 100, 100);
        add(logoLabel);

        // Title
        titleLabel = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 102, 204));
        titleLabel.setBounds(150, 50, 600, 30);
        add(titleLabel);

        // ID Label
        idLabel = new JLabel("Enter Teacher ID:");
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        idLabel.setBounds(200, 160, 180, 30);
        add(idLabel);

        // ID Text Field
        idField = new JTextField();
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        idField.setBounds(400, 160, 200, 30);
        idField.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        add(idField);

        // Button
        enterButton = new JButton("GET");
        enterButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        enterButton.setBounds(300, 250, 180, 40);
        enterButton.setBackground(new Color(0, 102, 204));
        enterButton.setForeground(Color.WHITE);
        enterButton.setFocusPainted(false);
        enterButton.setBorder(BorderFactory.createEmptyBorder());
        enterButton.addActionListener(this);
        add(enterButton);
        setResizable(false);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterButton) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Teacher ID!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            userSql sq=new userSql();
            sq.userDetails(id);

            new userDetails(sq);

            idField.setText("");
        }
    }
}
