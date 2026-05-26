import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class TeacherPanel extends JFrame {

    private JPanel panel;
    private JLabel labelWelcome;
    private JButton buttonShowMarks;
    private JTable marksTable;
    private JScrollPane tableScrollPane;

    // Store the generated random marks for each student
    private Map<String, Integer> mathMarks = new HashMap<>();
    private Map<String, Integer> englishMarks = new HashMap<>();
    private Map<String, Integer> scienceMarks = new HashMap<>();
    private Map<String, Integer> generalKnowledgeMarks = new HashMap<>();

    public TeacherPanel() {
        SwingUtilities.invokeLater(() -> {
            initializeComponents();

            this.setTitle("Teacher Panel");
             this.setSize(2000, 1000); 
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setVisible(true);
        });
    }

    private void initializeComponents() {
        panel = new JPanel(null);
         panel.setBackground(Color.PINK);
		 
        labelWelcome = new JLabel("Welcome, Teacher!");
       labelWelcome.setBounds(650, 90, 500, 250);
         labelWelcome.setFont(new Font("Cambria", Font.BOLD, 30));
        panel.add(labelWelcome);

        buttonShowMarks = new JButton("Show Student Marks");
        buttonShowMarks.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        buttonShowMarks.setBounds(650, 300, 250, 30);
        panel.add(buttonShowMarks);

        buttonShowMarks.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showStudentMarks();
            }
        });

        marksTable = new JTable();
        tableScrollPane = new JScrollPane(marksTable);
        tableScrollPane.setBounds(500, 400, 600, 300);
        panel.add(tableScrollPane);

        add(panel);
    }

    private void showStudentMarks() {
        // Replace this method with your logic to fetch and display student marks
        // For simplicity, we'll create a sample data model

        // Sample data for three students and four subjects
        Object[][] data = {
                {"22-49904-3", getMathMark("22-49904-3"), getEnglishMark("22-49904-3"),
                        getScienceMark("22-49904-3"), getGeneralKnowledgeMark("22-49904-3")},
                {"22-49880-3", getMathMark("22-49880-3"), getEnglishMark("22-49880-3"),
                        getScienceMark("22-49880-3"), getGeneralKnowledgeMark("22-49880-3")},
                {"123", getMathMark("123"), getEnglishMark("123"),
                        getScienceMark("123"), getGeneralKnowledgeMark("123")}
        };

        String[] columnNames = {"Student ID", "Math", "English", "Science", "General Knowledge"};

        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        marksTable.setModel(model);
    }

    // Replace these methods with actual methods to fetch marks from respective classes
    private int getMathMark(String studentId) {
        if (!mathMarks.containsKey(studentId)) {
            // For simplicity, store the random mark between 0 and 10
            mathMarks.put(studentId, (int) (Math.random() * 11));
        }
        return mathMarks.get(studentId);
    }

    private int getEnglishMark(String studentId) {
        if (!englishMarks.containsKey(studentId)) {
            // For simplicity, store the random mark between 0 and 10
            englishMarks.put(studentId, (int) (Math.random() * 11));
        }
        return englishMarks.get(studentId);
    }

    private int getScienceMark(String studentId) {
        if (!scienceMarks.containsKey(studentId)) {
            // For simplicity, store the random mark between 0 and 10
            scienceMarks.put(studentId, (int) (Math.random() * 11));
        }
        return scienceMarks.get(studentId);
    }

    private int getGeneralKnowledgeMark(String studentId) {
        if (!generalKnowledgeMarks.containsKey(studentId)) {
            // For simplicity, store the random mark between 0 and 10
            generalKnowledgeMarks.put(studentId, (int) (Math.random() * 11));
        }
        return generalKnowledgeMarks.get(studentId);
    }

    public static void main(String[] args) {
        new TeacherPanel();
    }
}
