import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class College extends JFrame implements ActionListener {

    private JMenuBar menuBar;
    private JMenu userMenu, studentMenu, adminMenu;
    private JMenuItem userLogin, userSignup, studentLogin, studentSignup, adminLogin, adminSignup;
    private JLabel backgroundLabel, titleLabel;

    public College() {
        setResizable(false);
        setTitle("Nalanda Institute of Technology");
        setLayout(null);
        setBounds(520, 150, 800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // === Create Menu Bar ===
        menuBar = new JMenuBar();
        userMenu = createMenu("User", userLogin = createMenuItem("Login"), userSignup = createMenuItem("Sign Up"));
        studentMenu = createMenu("Student", studentLogin = createMenuItem("Login"), studentSignup = createMenuItem("Sign Up"));
        adminMenu = createMenu("Admin", adminLogin = createMenuItem("Login"), adminSignup = createMenuItem("Sign Up"));

        menuBar.add(userMenu);
        menuBar.add(studentMenu);
        menuBar.add(adminMenu);
        setJMenuBar(menuBar);

        // === Title Label ===
        titleLabel = new JLabel("NALANDA INSTITUTE OF TECHNOLOGY", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 51, 153)); // Dark blue
        titleLabel.setBounds(0, 0, 800, 40);
        add(titleLabel);

        // === Background Image ===
        ImageIcon imageIcon = null;
        try {
            imageIcon = new ImageIcon(getClass().getResource("img/IMG_20240104_121023.jpg"));
            imageIcon = resizeImage(imageIcon, 800, 540); // faster resize
        } catch (Exception e) {
            System.out.println("Error loading image: " + e.getMessage());
        }

        backgroundLabel = new JLabel(imageIcon);
        backgroundLabel.setBounds(0, 40, 800, 540);
        add(backgroundLabel);

        setVisible(true);
    }

    // === Helper: Create Menu ===
    private JMenu createMenu(String title, JMenuItem... items) {
        JMenu menu = new JMenu(title);
        for (JMenuItem item : items) {
            menu.add(item);
        }
        return menu;
    }

    // === Helper: Create Menu Item ===
    private JMenuItem createMenuItem(String title) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(this);
        return item;
    }

    // === Helper: Fast image resize ===
    private ImageIcon resizeImage(ImageIcon icon, int width, int height) {
        Image img = icon.getImage();
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = resized.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(img, 0, 0, width, height, null);
        g2.dispose();
        return new ImageIcon(resized);
    }

    // === Handle Menu Actions ===
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == userLogin) {
            new ulogin();
        } else if (src == userSignup) {
            new userSignPage();
        } else if (src == studentLogin) {
            new sloginpage();
        } else if (src == studentSignup) {
            new sSigninpage();
        } else if (src == adminLogin) {
            new alogin();
        } else if (src == adminSignup) {
            new adminSign();
        }
        // If needed: dispose(); // closes current frame
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(College::new);
    }
}
