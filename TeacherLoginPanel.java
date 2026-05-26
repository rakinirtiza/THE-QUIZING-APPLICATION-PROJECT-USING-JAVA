import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TeacherLoginPanel extends JFrame {

    private JPanel panel;
    private JLabel labelLogin;
    private JLabel labelUsername;
    private JTextField textUsername;
    private JLabel labelPassword;
    private JPasswordField password;
	JLabel welcomeLabel;
    private JButton buttonLogin;

    public TeacherLoginPanel() {
        SwingUtilities.invokeLater(() -> {
            initializeComponents();

            this.setTitle("Teacher Login");
            this.setSize(2000, 1000); 
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setVisible(true);
        });
    }

    private void initializeComponents() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.PINK);
		
		        welcomeLabel = new JLabel("Q");
        welcomeLabel.setBounds(420, 100, 400, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 70));
        panel.add(welcomeLabel);

        welcomeLabel = new JLabel(" UIZZER-");
        welcomeLabel.setBounds(465, 120, 400, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 26));
        panel.add(welcomeLabel);

        welcomeLabel = new JLabel("THE PERFECT APP FOR STUDENTS ");
        welcomeLabel.setBounds(550, 170, 600, 100);
        welcomeLabel.setFont(new Font("Cambria", Font.BOLD, 26));
        panel.add(welcomeLabel);

        labelLogin = new JLabel("Teacher Login");
        labelLogin.setBounds(660, 250, 400, 100);
        labelLogin.setFont(new Font("Cambria", Font.BOLD, 28));
        panel.add(labelLogin);

        labelUsername = new JLabel("Username:");
        labelUsername.setBounds(470, 400, 180, 40);
        labelUsername.setFont(new Font("Cambria", Font.BOLD, 20));
        panel.add(labelUsername);

        textUsername = new JTextField();
        textUsername.setBounds(620, 400, 300, 40);
		textUsername.setFont(new Font("Cambria", Font.BOLD, 20));
        panel.add(textUsername);

        labelPassword = new JLabel("Password:");
        labelPassword.setBounds(470, 475, 220, 40);
        labelPassword.setFont(new Font("Cambria", Font.BOLD, 20));
        panel.add(labelPassword);

        password = new JPasswordField();
        password.setBounds(620, 475, 300, 40);
		 password.setFont(new Font("Cambria", Font.BOLD, 20));
        password.setEchoChar('*');
        panel.add(password);

        buttonLogin = new JButton("Log in");
        buttonLogin.setFont(new Font("Cambria", Font.BOLD, 20));
        buttonLogin.setBounds(700, 560, 120, 40);
        panel.add(buttonLogin);

        buttonLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        add(panel);
    }

    private void handleLogin() {
        String enteredUsername = textUsername.getText().trim();
        String enteredPassword = new String(password.getPassword());

        // Check if entered credentials match the fixed teacher credentials
        if ("Admin".equals(enteredUsername) && "Admin".equals(enteredPassword)) {
            JOptionPane.showMessageDialog(null, "Teacher Login Successful.");
            openTeacherPanel();
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Username or Password");
        }
    }

    private void openTeacherPanel() {
        // Replace this method with your logic to open the teacher panel or perform other actions
        new TeacherPanel();
    }

    public static void main(String[] args) {
        new TeacherLoginPanel();
    }
}
