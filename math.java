import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.util.List;

public class math extends JFrame {

    private static final String[] questions = {
            "What is the sum of 7 and 9?",
            "If a rectangle has a length of 12 units and a width of 5 units, what is its area?",
            "Solve the equation: 3x - 5 = 10?",
            "If a triangle has angles measuring 30 degrees, 60 degrees, and 90 degrees, what type of triangle is it?",
            "Calculate the product of 4 and 6.",
            "Find the perimeter of a square with a side length of 8 units.",
            "Divide 45 by 9. ",
            "If a train travels at a speed of 50 miles per hour, how far will it travel in 3 hours?",
            "A box contains 25 red balls and 15 blue balls. What is the probability of randomly selecting a red ball from the box?",
            "What is the sum of 17 and 19?"
    };

    private static final String[][] options = {
            {"16", "12", "14", "10"},
            {"30", "60", "40", "25"},
            {"2", "5", "3", "7"},
            {"Equilateral", "Isosceles", "Scalene", "Right-angled"},
            {"24", "30", "18", "10"},
            {"32", "24", "40", "48"},
            {"4", "3", "5", "6"},
            {"100", "150", "200", "250"},
            {"0.5", "0.6", "0.4", "0.7"},
            {"36", "38", "40", "42"}
    };

    private static final String[] correctAnswers = {"16", "60", "5", "Right-angled", "24", "32", "5", "150", "0.5", "36"};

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

    public math() {
        setTitle("Math Exam");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();
        updateQuestion();
        startTimer();

        // Set the background color to pink
        getContentPane().setBackground(new Color(255, 182, 193));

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
        optionsPanel.setBackground(new Color(255, 182, 193));
        for (int i = 0; i < 4; i++) {
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.addActionListener(new NextButtonListener());
        nextButton.setBackground(new Color(255, 105, 180));
        nextButton.setForeground(Color.WHITE);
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
        int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
        int screenHeight = Toolkit.getDefaultToolkit().getScreenSize().height;

        JOptionPane.showMessageDialog(this,
                "Exam completed! Your final score is: " + score + "/" + TOTAL_QUESTIONS,
                "Results",
                JOptionPane.INFORMATION_MESSAGE);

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
        scrollPane.setPreferredSize(new Dimension(screenWidth, screenHeight));
        JOptionPane.showMessageDialog(this, scrollPane, "Correct Answers", JOptionPane.INFORMATION_MESSAGE);

        System.exit(0);
    }

    private class OptionSelectedListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            nextButton.setEnabled(true);
            stopTimer();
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
            startTimer();
        }
    }

    private void checkAnswer(String selectedOption) {
        if (selectedOption.equalsIgnoreCase(correctAnswers[currentQuestion])) {
            score++;
        }

        // Store the correct answer for later display
        correctAnswersList.add(correctAnswers[currentQuestion]);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new math());
    }
}
