import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.util.List;

public class GeneralKnowledgeExam extends JFrame {

    private static final String[] questions = {
            "Which planet is known as the 'Red Planet'?",
            "What is the capital of Australia?",
            "Who painted the Mona Lisa?",
            "Which is the largest ocean on Earth?",
            "What is the currency of Japan?",
            "Who wrote 'Romeo and Juliet'?",
            "What is the main component of the Earth's atmosphere?",
            "In which year did Christopher Columbus reach the Americas?",
            "What is the largest mammal on Earth?",
            "What is the national flower of Japan?"
    };

    private static final String[][] options = {
            {"Mars", "Venus", "Jupiter", "Saturn"},
            {"Sydney", "Melbourne", "Canberra", "Perth"},
            {"Vincent van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Claude Monet"},
            {"Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean"},
            {"Yen", "Won", "Ringgit", "Baht"},
            {"William Shakespeare", "Charles Dickens", "Jane Austen", "Mark Twain"},
            {"Oxygen", "Nitrogen", "Carbon dioxide", "Argon"},
            {"1492", "1588", "1776", "1498"},
            {"Elephant", "Blue whale", "Giraffe", "Hippopotamus"},
            {"Rose", "Cherry blossom", "Tulip", "Lotus"}
    };

    private static final String[] correctAnswers = {"Mars", "Canberra", "Leonardo da Vinci", "Pacific Ocean", "Yen",
            "William Shakespeare", "Nitrogen", "1492", "Blue whale", "Cherry blossom"};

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

    public GeneralKnowledgeExam() {
        setTitle("General Knowledge Exam");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();
        updateQuestion();
        startTimer();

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
        optionsPanel.setBackground(new Color(255, 228, 181)); // Set background color
        for (int i = 0; i < 4; i++) {
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.addActionListener(new NextButtonListener());
        nextButton.setBackground(new Color(255, 165, 0)); // Set background color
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
        int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
        int screenHeight = Toolkit.getDefaultToolkit().getScreenSize().height;

        JOptionPane.showMessageDialog(this,
                "General Knowledge Exam completed! Your final score is: " + score + "/" + TOTAL_QUESTIONS,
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
        SwingUtilities.invokeLater(() -> new GeneralKnowledgeExam());
    }
}
