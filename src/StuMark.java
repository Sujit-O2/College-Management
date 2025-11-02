import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class StuMark extends JFrame implements ActionListener {
    JLabel[] semLabels = new JLabel[8];
    JLabel[] marks = new JLabel[8];
    JButton[] updateButtons = new JButton[8];
    JLabel cgpaLabel;
    JButton refreshBtn;
    JDialog[] dialogs = new JDialog[8];
    JTextField[] inputs = new JTextField[8];
    JButton[] uploadBtns = new JButton[8];

    stuSql su;
    String reg_no;

    public StuMark(stuSql su, String reg_no) {
        this.su = su;
        this.reg_no = reg_no;
                setResizable(false);


        setTitle("Student Marks - " + su.name);
        getContentPane().setBackground(new Color(240, 247, 255));
        setLayout(new BorderLayout());

        // Header
        JLabel title = new JLabel("Student Marks Overview", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(30, 60, 150));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // Panel for marks grid
        JPanel gridPanel = new JPanel(new GridLayout(9, 3, 10, 10));
        gridPanel.setBackground(Color.WHITE);
        gridPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(150, 180, 255), 2, true),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 16);
        Font valueFont = new Font("Segoe UI", Font.BOLD, 16);

        float[] allMarks = {
                su.mark1, su.mark2, su.mark3, su.mark4,
                su.mark5, su.mark6, su.mark7, su.mark8
        };

        // Create semester rows
        for (int i = 0; i < 8; i++) {
            semLabels[i] = new JLabel("Semester " + (i + 1) + " :");
            semLabels[i].setFont(labelFont);

            marks[i] = new JLabel(String.valueOf(allMarks[i]));
            marks[i].setFont(valueFont);
            marks[i].setForeground(new Color(40, 90, 180));

            updateButtons[i] = new JButton("Update");
            updateButtons[i].setBackground(new Color(60, 120, 250));
            updateButtons[i].setForeground(Color.WHITE);
            updateButtons[i].setFocusPainted(false);
            updateButtons[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            updateButtons[i].addActionListener(this);
            updateButtons[i].setActionCommand("update" + i);

            gridPanel.add(semLabels[i]);
            gridPanel.add(marks[i]);
            gridPanel.add(updateButtons[i]);
        }

        // CGPA
        JLabel cgpaText = new JLabel("CGPA :");
        cgpaText.setFont(new Font("Segoe UI", Font.BOLD, 17));
        cgpaLabel = new JLabel(calculateCGPA(allMarks));
        cgpaLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        cgpaLabel.setForeground(new Color(20, 80, 120));

        refreshBtn = new JButton("Refresh");
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshBtn.setBackground(new Color(60, 120, 250));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        refreshBtn.setActionCommand("refresh");
        refreshBtn.addActionListener(this);

        gridPanel.add(cgpaText);
        gridPanel.add(cgpaLabel);
        gridPanel.add(refreshBtn);

        add(gridPanel, BorderLayout.CENTER);

        // Frame settings
        setBounds(600, 200, 600, 600);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Initialize dialogs
        for (int i = 0; i < 8; i++) createDialog(i);
    }

    private void createDialog(int index) {
        dialogs[index] = new JDialog(this, "Update Semester " + (index + 1), true);
        dialogs[index].setLayout(null);
        dialogs[index].setSize(400, 200);
        dialogs[index].setLocationRelativeTo(this);
        dialogs[index].getContentPane().setBackground(new Color(245, 248, 255));

        JLabel prompt = new JLabel("Enter Mark (%):");
        prompt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        prompt.setBounds(50, 30, 120, 30);
        dialogs[index].add(prompt);

        inputs[index] = new JTextField();
        inputs[index].setBounds(180, 30, 120, 30);
        dialogs[index].add(inputs[index]);

        uploadBtns[index] = new JButton("Upload");
        uploadBtns[index].setBounds(150, 90, 100, 30);
        uploadBtns[index].setBackground(new Color(50, 150, 80));
        uploadBtns[index].setForeground(Color.WHITE);
        uploadBtns[index].setFocusPainted(false);
        uploadBtns[index].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        uploadBtns[index].setActionCommand("upload" + index);
        uploadBtns[index].addActionListener(this);
        dialogs[index].add(uploadBtns[index]);
    }

    private String calculateCGPA(float[] marks) {
        float sum = 0;
        int count = 0;
        for (float m : marks) {
            if (m > 0) {
                sum += m;
                count++;
            }
        }
        float avg = (count == 0) ? 0 : sum / count;
        return String.format("%.2f", avg);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Open dialog
        if (cmd.startsWith("update")) {
            int idx = Integer.parseInt(cmd.substring(6));
            dialogs[idx].setVisible(true);
        }

        // Upload mark
        if (cmd.startsWith("upload")) {
            int idx = Integer.parseInt(cmd.substring(6));
            try {
                float newMark = Float.parseFloat(inputs[idx].getText());
                su.markUpdate("mark" + (idx + 1), newMark, reg_no);
                marks[idx].setText(String.valueOf(newMark));
                dialogs[idx].setVisible(false);
                cgpaLabel.setText(calculateCGPA(getCurrentMarks()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Refresh
        if (cmd.equals("refresh")) {
            cgpaLabel.setText(calculateCGPA(getCurrentMarks()));
            JOptionPane.showMessageDialog(this, "Data refreshed successfully!");
        }
    }

    private float[] getCurrentMarks() {
        float[] m = new float[8];
        for (int i = 0; i < 8; i++) {
            try {
                m[i] = Float.parseFloat(marks[i].getText());
            } catch (Exception e) {
                m[i] = 0;
            }
        }
        return m;
    }
}
