import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class quizzer extends JFrame {
    JPanel panel;
    JLabel welcomeLabel, identityLabel;
    JButton studentBtn, teacherBtn;
    Font myFont;
    ImageIcon img;

    public quizzer() {
        super("The Quizzing Application");
        this.setSize(2000, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        img = new ImageIcon("quizzer.jpg");
        JLabel backgroundLabel = new JLabel(img);
        backgroundLabel.setBounds(310, 200, 850, 350);
        add(backgroundLabel);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.PINK);

        welcomeLabel = new JLabel("Welcome to Quizzer!!!");
        welcomeLabel.setBounds(550, 30, 500, 230);
        welcomeLabel.setBackground(Color.CYAN);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 36));
        panel.add(welcomeLabel);

        identityLabel = new JLabel("Choose your identity -");
        identityLabel.setFont(new Font("Arial", Font.ITALIC, 32));
        identityLabel.setBounds(470, 500, 500, 230);
        panel.add(identityLabel);

        studentBtn = new JButton("Student");
        studentBtn.setBounds(810, 570, 160, 40);
        studentBtn.setFont(new Font("Cambria", Font.BOLD, 20));
        studentBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open the student window
                student studentWindow = new student();
                studentWindow.setVisible(true);
            }
        });
        panel.add(studentBtn);

        teacherBtn = new JButton("Teacher");
        teacherBtn.setBounds(810, 630, 160, 40);
        teacherBtn.setFont(new Font("Cambria", Font.BOLD, 20));
        teacherBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open the teacher login window
                TeacherLoginPanel teacherLoginWindow = new TeacherLoginPanel();
                teacherLoginWindow.setVisible(true);
            }
        });
        panel.add(teacherBtn);

        this.add(panel);
    }

    public static void main(String[] args) {
        quizzer quizzerWindow = new quizzer();
        quizzerWindow.setVisible(true);
    }
}
