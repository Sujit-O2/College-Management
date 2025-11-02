import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class userDetails extends JFrame{

    JLabel nameLabel, idLabel, qualLabel, expLabel, genderLabel, branchLabel, addrLabel;
    JLabel nameVal, idVal, qualVal, expVal, genderVal, branchVal;
    JTextArea addressArea;
    JButton backBtn;
    userSql suu;

    public userDetails(userSql su) {
        this.suu = su;

        // 🌈 Frame setup
        setTitle("User Profile - NIT");
        setSize(800, 750);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        // 🌆 Header panel
        JPanel header = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 80, 180), getWidth(), getHeight(), new Color(0, 180, 255));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setLayout(null);
        header.setBounds(0, 0, 800, 120);
        add(header);

        JLabel headerTitle = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setBounds(180, 40, 600, 40);
        header.add(headerTitle);

        // 🎓 Logo
        ImageIcon icon = new ImageIcon(getClass().getResource("img\\logo (23).png"));
        Image scaled = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaled));
        logo.setBounds(50, 15, 100, 90);
        header.add(logo);

        // 📋 Profile container
        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(null);
        profilePanel.setBounds(100, 160, 600, 460);
        profilePanel.setBackground(Color.WHITE);
        profilePanel.setBorder(new LineBorder(new Color(200, 200, 200), 2, true));
        add(profilePanel);

        // 🏷 Labels
        String[] titles = { "Name:", "ID:", "Qualification:", "Branch:", "Experience:", "Gender:", "Address:" };
        JLabel[] labels = new JLabel[titles.length];
        int y = 40;
        for (int i = 0; i < titles.length; i++) {
            labels[i] = new JLabel(titles[i]);
            labels[i].setFont(new Font("Segoe UI", Font.BOLD, 16));
            labels[i].setForeground(new Color(50, 50, 50));
            labels[i].setBounds(60, y, 200, 30);
            profilePanel.add(labels[i]);
            y += 50;
        }

        // 🧠 Values
        nameVal = new JLabel(suu.name);
        idVal = new JLabel(suu.id);
        qualVal = new JLabel(suu.qualifi);
        branchVal = new JLabel(suu.branch);
        expVal = new JLabel(suu.exp);
        genderVal = new JLabel(suu.gender);
                setResizable(false);


        JLabel[] vals = { nameVal, idVal, qualVal, branchVal, expVal, genderVal };
        y = 40;
        for (JLabel v : vals) {
            v.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            v.setForeground(new Color(70, 70, 70));
            v.setBounds(280, y, 250, 30);
            profilePanel.add(v);
            y += 50;
        }

        // 🏠 Address area
        addressArea = new JTextArea(suu.address);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setEditable(false);
        addressArea.setBackground(new Color(250, 250, 250));
        addressArea.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.LIGHT_GRAY, 1, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        JScrollPane scroll = new JScrollPane(addressArea);
        scroll.setBounds(280, 340, 250, 80);
        scroll.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        profilePanel.add(scroll);

        

        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
    }

}
