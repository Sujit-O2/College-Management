import java.awt.*;
import javax.swing.*;

public class admiDetails extends JFrame {

    private JLabel titleLabel, logoLabel;
    private JLabel nameLabel, idLabel, postLabel, expLabel, genderLabel, addressLabel;
    private JLabel nameValue, idValue, postValue, expValue, genderValue, addressValue;
    private ImageIcon logoIcon;

    public admiDetails(adminSql adminData) {
                setResizable(false);


        setTitle("Admin Details - Nalanda Institute of Technology");
        setBounds(500, 100, 900, 900);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // === Title ===
        titleLabel = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 51, 153));
        titleLabel.setBounds(150, 20, 600, 40);
        add(titleLabel);

        // === Logo ===
        try {
            logoIcon = new ImageIcon(getClass().getResource("img/logo (23).png"));
            Image scaledImg = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            logoIcon = new ImageIcon(scaledImg);
        } catch (Exception e) {
            System.out.println("Logo load error: " + e.getMessage());
        }
        logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(720, 10, 150, 150);
        add(logoLabel);

        // === Labels ===
        int labelX = 250, valueX = 500, startY = 150, gap = 70;

        nameLabel = createLabel("Name :", labelX, startY);
        idLabel = createLabel("ID :", labelX, startY + gap);
        postLabel = createLabel("Your Post :", labelX, startY + 2 * gap);
        expLabel = createLabel("Experience :", labelX, startY + 3 * gap);
        genderLabel = createLabel("Gender :", labelX, startY + 4 * gap);
        addressLabel = createLabel("Address (with contact no.):", labelX, startY + 5 * gap);

        add(nameLabel);
        add(idLabel);
        add(postLabel);
        add(expLabel);
        add(genderLabel);
        add(addressLabel);

        // === Dynamic Data ===
        nameValue = createValue(adminData.name, valueX, startY);
        idValue = createValue(adminData.id, valueX, startY + gap);
        postValue = createValue(adminData.post, valueX, startY + 2 * gap);
        expValue = createValue(adminData.exp, valueX, startY + 3 * gap);
        genderValue = createValue(adminData.gender, valueX, startY + 4 * gap);
        addressValue = createValue(adminData.address, valueX, startY + 5 * gap);

        add(nameValue);
        add(idValue);
        add(postValue);
        add(expValue);
        add(genderValue);
        add(addressValue);


        setVisible(true);
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        lbl.setBounds(x, y, 230, 40);
        return lbl;
    }

    private JLabel createValue(String text, int x, int y) {
        JLabel lbl = new JLabel(text != null ? text : "N/A");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lbl.setBounds(x, y, 300, 40);
        return lbl;
    }
}

