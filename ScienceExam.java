import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.util.List;

public class ScienceExam extends JFrame {

    private static final String[] questions = {
            "What is the chemical symbol for water?",
            "Which planet is known as the 'Red Planet'?",
            "What is the powerhouse of the cell?",
            "Who developed the theory of relativity?",
            "What is the largest mammal on Earth?",
            "Which gas do humans exhale when they breathe?",
            "What is the process by which plants make their own food?",
            "Who is known as the 'Father of Modern Physics'?",
            "What is the speed of light?",
            "Which gas is responsible for the greenhouse effect?"
    };

    private static final String[][] options = {
            {"H2O", "CO2", "O2", "N2"},
            {"Mars", "Venus", "Jupiter", "Saturn"},
            {"Nucleus", "Mitochondria", "Chloroplast", "Ribosome"},
            {"Isaac Newton", "Galileo Galilei", "Niels Bohr", "Albert Einstein"},
            {"Elephant", "Blue whale", "Giraffe", "Hippopotamus"},
            {"Oxygen", "Carbon dioxide", "Nitrogen", "Helium"},
            {"Photosynthesis", "Respiration", "Transpiration", "Fermentation"},
            {"Isaac Newton", "Galileo Galilei", "Niels Bohr", "Albert Einstein"},
            {"300,000 km/s", "150,000 km/s", "100,000 km/s", "200,000 km/s"},
            {"Carbon dioxide", "Oxygen", "Methane", "Nitrous oxide"}
    };

    private static final String[] correctAnswers = {"H2O", "Mars", "Mitochondria", "Albert Einstein", "Blue whale",
            "Carbon dioxide", "Photosynthesis", "Albert Einstein", "300,000 km/s", "Carbon dioxide"};

    private static final int TOTAL_QUESTIONS = 10;
    private static final int TIME_PER_QUESTION = 10; // in seconds

    private JLabel questionLabel;
    private ButtonGroup optionGroup;
    private JRadioButton[] optionButtons;
    private JButton nextButton;

    private int currentQuestion = 0;
    private int score = 0;
    private Timer timer;
    private int timeLeft;

    private List<String> correctAnswersList = new ArrayList<>();

    public ScienceExam() {
        setTitle("Science Exam");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();
        updateQuestion();
        startTimer();

        // Set the background color to a light blue
        getContentPane().setBackground(new Color(173, 216, 230));

        setVisible(true);
    }

    private void initializeComponents() {
        setLayout(new BorderLayout());

        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel, BorderLayout.NORTH);

        optionGroup = new ButtonGroup();
        optionButtons = new JRadioButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].addActionListener(new OptionSelectedListener());
            optionGroup.add(optionButtons[i]);
        }

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        optionsPanel.setBackground(new Color(173, 216, 230)); // Set background color
        for (int i = 0; i < 4; i++) {
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.addActionListener(new NextButtonListener());
        nextButton.setBackground(new Color(0, 191, 255)); // Set background color
        nextButton.setForeground(Color.WHITE); // Set text color
        add(nextButton, BorderLayout.SOUTH);
    }

    private void updateQuestion() {
        if (currentQuestion < TOTAL_QUESTIONS) {
            questionLabel.setText(questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[currentQuestion][i]);
                optionButtons[i].setActionCommand(options[currentQuestion][i]);
                optionButtons[i].setEnabled(true);
            }
            nextButton.setEnabled(false);
            resetTimer();
        } else {
            showResult();
        }
    }

    private void startTimer() {
        timeLeft = TIME_PER_QUESTION;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (timeLeft > 0) {
                        questionLabel.setText(questions[currentQuestion] + " (Time left: " + timeLeft + "s)");
                        timeLeft--;
                    } else {
                        checkAnswer("Time's up!");
                        currentQuestion++;
                        updateQuestion();
                    }
                });
            }
        }, 0, 1000);
    }

    private void resetTimer() {
        timeLeft = TIME_PER_QUESTION;
    }

    private void stopTimer() {
        timer.cancel();
    }

    private void showResult() {
        stopTimer();
        // Display correct answers along with questions
        StringBuilder resultText = new StringBuilder("Correct Answers:\n");
        for (int i = 0; i < TOTAL_QUESTIONS; i++) {
            resultText.append("Question ").append(i + 1).append(": ").append(questions[i]).append("\n")
                    .append("   Correct Answer: ").append(correctAnswersList.get(i)).append("\n\n");
        }

        JTextArea textArea = new JTextArea(resultText.toString());
        textArea.setFont(new Font("Arial", Font.BOLD, 14));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        JOptionPane.showMessageDialog(this, scrollPane, "Correct Answers", JOptionPane.INFORMATION_MESSAGE);

        // Store the user's marks with their login username
        String username = JOptionPane.showInputDialog(this, "Enter your login username:");
        if (username != null && !username.isEmpty()) {
            // Store the marks in a file or database along with the username
            // For simplicity, we'll just display it in a dialog
            JOptionPane.showMessageDialog(this, "Marks for " + username + ": " + score + "/" + TOTAL_QUESTIONS,
                    "User Marks", JOptionPane.PLAIN_MESSAGE);
        }
        System.exit(0);
    }

    private class OptionSelectedListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            nextButton.setEnabled(true);
            stopTimer(); // Stop the timer when an option is selected
        }
    }

    private class NextButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setEnabled(false);
            }

            String selectedOption = optionGroup.getSelection().getActionCommand();
            checkAnswer(selectedOption);

            currentQuestion++;
            updateQuestion();
            startTimer(); // Start the timer for the next question
        }
    }

    private void checkAnswer(String selectedOption) {
        if (selectedOption.equalsIgnoreCase(correctAnswers[currentQuestion])) {
            score++;
            correctAnswersList.add("Correct!");
        } else {
            correctAnswersList.add("Incorrect. The correct answer is: " + correctAnswers[currentQuestion]);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScienceExam());
    }
}
