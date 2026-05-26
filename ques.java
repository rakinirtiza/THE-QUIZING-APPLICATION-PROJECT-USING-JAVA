import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ques extends JFrame {
    JPanel panel;
    JLabel chooseLabel, welcomeLabel;
    Font myFont;
    JComboBox<String> combo;
    JButton lgnBtn;

    public ques() {
        super("Choosing Subject");
        this.setSize(2000, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.PINK);

        welcomeLabel = new JLabel("Never Stop Learning,");
        welcomeLabel.setBounds(550, 30, 500, 230);
        welcomeLabel.setBackground(Color.CYAN);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 24));
        panel.add(welcomeLabel);

        welcomeLabel = new JLabel("Knowledge is Power.");
         welcomeLabel.setBounds(600, 90, 500, 230);
        welcomeLabel.setBackground(Color.CYAN);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 24));
        panel.add(welcomeLabel);

        chooseLabel = new JLabel("Select Your Subject:");
        chooseLabel.setBounds(420, 300, 350, 40);
        chooseLabel.setFont(new Font("Cambria", Font.BOLD, 20));
        panel.add(chooseLabel);

        String items[] = {"English", "General Math", "Science", "General Knowledge"};
        combo = new JComboBox<>(items);
        combo.setBounds(750,370,240,35);
        combo.setFont(new Font("Cambria", Font.ITALIC, 16));
        panel.add(combo);

        lgnBtn = new JButton("Select");
       lgnBtn.setBounds(700,600,120,40);
        lgnBtn.setFont(new Font("Cambria", Font.BOLD, 16));
        lgnBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedSubject = combo.getSelectedItem().toString();
                openExam(selectedSubject);
            }
        });
        panel.add(lgnBtn);

        this.add(panel);
    }

    private void openExam(String subject) {
        switch (subject) {
            case "English":
                SwingUtilities.invokeLater(() -> new EnglishExam());
                break;
            case "General Math":
                SwingUtilities.invokeLater(() -> new math());
                break;
            case "Science":
                SwingUtilities.invokeLater(() -> new ScienceExam());
                break;
            case "General Knowledge":
                SwingUtilities.invokeLater(() -> new GeneralKnowledgeExam());
                break;
            default:
                JOptionPane.showMessageDialog(this, "Invalid subject selection");
        }
    }

    public static void main(String[] args) {
        ques quesWindow = new ques();
        quesWindow.setVisible(true);
    }
}
