import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.util.List;

public class EnglishExam extends JFrame {

    private static final String[] questions = {
            "What is the synonym for 'happy'?",
            "Which word is an antonym of 'brave'?",
            "Who wrote 'To Kill a Mockingbird'?",
            "What is the plural form of 'child'?",
            "Which sentence is grammatically correct?",
            "What is the past tense of 'run'?",
            "Identify the correct punctuation: This is a beautiful day",
            "Who is the author of 'Pride and Prejudice'?",
            "What is the meaning of the word 'ephemeral'?",
            "Which country is known as the 'Land of Poets'?"
    };

    private static final String[][] options = {
            {"Joyful", "Sad", "Angry", "Excited"},
            {"Cowardly", "Fearless", "Timid", "Bold"},
            {"J.K. Rowling", "Harper Lee", "Charles Dickens", "Mark Twain"},
            {"Children", "Childs", "Childes", "Child"},
            {"She doesn't like pizza.", "They were playing in the park.", "He doesn't have a car.", "She doesn't want ice cream."},
            {"Ran", "Runned", "Running", "Had run"},
            {"This is a beautiful day?", "This is a beautiful day!", "This is a beautiful day.", "This is a beautiful day,"},
            {"Jane Austen", "Emily Brontë", "Charlotte Brontë", "Leo Tolstoy"},
            {"Temporary", "Eternal", "Hidden", "Beautiful"},
            {"Italy", "Greece", "France", "England"}
    };

    private static final String[] correctAnswers = {"Joyful", "Cowardly", "Harper Lee", "Children", "She doesn't want ice cream.",
            "Ran", "This is a beautiful day.", "Jane Austen", "Temporary", "Greece"};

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

    public EnglishExam() {
        setTitle("English Exam");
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
        SwingUtilities.invokeLater(() -> new EnglishExam());
    }
}
