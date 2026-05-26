import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class student extends JFrame {
    JPanel panel;
    JLabel userLabel, passwordLabel, welcomeLabel;
    JTextField userTF;
    JPasswordField passwordTF;
    JButton lgnBtn, exitBtn;
    Font myFont;

    // Map to store student credentials (replace with a database or more secure method)
    private final Map<String, String> studentCredentials = new HashMap<>();

    public student() {
        super("Student_Login");
        this.setSize(2000, 1000);  // Adjusted size for better visibility
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFont = new Font("Cambria", Font.PLAIN, 17);

        // Add multiple sets of student credentials to the map
        studentCredentials.put("22-49904-3", "samin");
        studentCredentials.put("22-49880-3", "saima");
        studentCredentials.put("123", "123");

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.PINK);

                welcomeLabel = new JLabel("Q");
        welcomeLabel.setBounds(420, 190, 400, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 70));
        panel.add(welcomeLabel);

        welcomeLabel = new JLabel(" UIZZER-");
        welcomeLabel.setBounds(460, 200, 400, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 26));
        panel.add(welcomeLabel);

        welcomeLabel = new JLabel("THE PERFECT APP FOR STUDENTS ");
        welcomeLabel.setBounds(550, 250, 600, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 26));
        panel.add(welcomeLabel);

        userLabel = new JLabel("   User name: ");
        userLabel.setBounds(470, 400, 180, 40);
        userLabel.setFont(new Font("Cambria", Font.BOLD, 20));
        userLabel.setOpaque(true);
        panel.add(userLabel);

        passwordLabel = new JLabel("   Password: ");
        passwordLabel.setBounds(470, 475, 220, 40);
        passwordLabel.setFont(new Font("Cambria", Font.BOLD, 20));
        passwordLabel.setOpaque(true);
        panel.add(passwordLabel);

        userTF = new JTextField();
        userTF.setBounds(620, 400, 300, 40);
        userTF.setFont(new Font("Cambria", Font.BOLD, 20));
        panel.add(userTF);

        passwordTF = new JPasswordField();
        passwordTF.setBounds(620, 475, 300, 40);
        passwordTF.setFont(new Font("Cambria", Font.BOLD, 20));
        passwordTF.setEchoChar('*');
        panel.add(passwordTF);


        lgnBtn = new JButton("Login");
        lgnBtn.setBounds(550, 560, 120, 40);
        lgnBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateLogin()) {
                    // Open the ques window
                    ques quesWindow = new ques();
                    quesWindow.setVisible(true);

                    // Close the current login window
                    dispose(); // or setVisible(false) if you want to keep it open in the background
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid login id and password. Please try again.");
                }
            }
        });
        panel.add(lgnBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(700, 560, 120, 40);
        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Exit the application
                System.exit(0);
            }
        });
        panel.add(exitBtn);

        this.add(panel);
    }

    private boolean validateLogin() {
        String enteredId = userTF.getText().trim();
        String enteredPassword = new String(passwordTF.getPassword());

        // Check if entered credentials match any stored credentials
        return studentCredentials.containsKey(enteredId) &&
                studentCredentials.get(enteredId).equals(enteredPassword);
    }

    public static void main(String[] args) {
        student studentWindow = new student();
        studentWindow.setVisible(true);
    }
}
