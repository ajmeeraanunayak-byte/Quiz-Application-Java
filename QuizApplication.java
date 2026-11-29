
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class QuizApplication extends JFrame {

    // Question class
    static class Question {
        String question;
        String[] options;
        int answer;

        Question(String question, String[] options, int answer) {
            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

    // Java Collection Framework: HashMap and ArrayList
    HashMap<String, ArrayList<Question>> questionBank =
            new HashMap<>();

    ArrayList<Question> quizQuestions;
    int currentQuestion = 0;
    int score = 0;

    String selectedSubject;

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    JComboBox<String> subjectBox;
    JLabel questionLabel;
    JLabel progressLabel;
    JRadioButton[] optionButtons = new JRadioButton[4];
    ButtonGroup optionGroup = new ButtonGroup();

    // Constructor
    public QuizApplication() {
        setTitle("Quiz Application - Java Collection Framework");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadQuestions();
        createHomePage();
        createQuizPage();
        createResultPage();

        add(mainPanel);
        cardLayout.show(mainPanel, "HOME");
        setVisible(true);
    }

    // Add questions to the question bank
    void addQuestion(String subject, String question,
                     String a, String b, String c, String d,
                     int answer) {

        questionBank.putIfAbsent(subject, new ArrayList<>());

        questionBank.get(subject).add(
            new Question(question,
                new String[]{a, b, c, d}, answer)
        );
    }

    // Store questions for different subjects
    void loadQuestions() {

        // JAVA
        addQuestion("Java", "Who developed Java?",
                "James Gosling", "Dennis Ritchie",
                "Bjarne Stroustrup", "Guido van Rossum", 0);

        addQuestion("Java", "Which keyword is used to inherit a class?",
                "implements", "extends", "inherit", "super", 1);

        addQuestion("Java", "Which collection allows duplicate elements?",
                "Set", "ArrayList", "HashSet", "TreeSet", 1);

        addQuestion("Java", "Which method is the entry point of Java?",
                "start()", "run()", "main()", "execute()", 2);

        // PYTHON
        addQuestion("Python", "Which symbol is used for comments?",
                "//", "#", "/*", "<!--", 1);

        addQuestion("Python", "Which data type stores key-value pairs?",
                "List", "Tuple", "Dictionary", "Set", 2);

        addQuestion("Python", "Who created Python?",
                "James Gosling", "Dennis Ritchie",
                "Guido van Rossum", "Tim Berners-Lee", 2);

        // C PROGRAMMING
        addQuestion("C Programming", "Who developed C language?",
                "Dennis Ritchie", "James Gosling",
                "Charles Babbage", "Ken Thompson", 0);

        addQuestion("C Programming", "Which function prints output in C?",
                "scanf()", "printf()", "input()", "display()", 1);

        addQuestion("C Programming", "Which symbol ends a C statement?",
                ":", ";", ".", ",", 1);

        // DBMS
        addQuestion("DBMS", "What is the full form of DBMS?",
                "Data Backup Management System",
                "Database Management System",
                "Digital Base Management System",
                "Data Building Management Software", 1);

        addQuestion("DBMS", "Which language is used to query databases?",
                "HTML", "CSS", "SQL", "XML", 2);

        addQuestion("DBMS", "What uniquely identifies a table row?",
                "Foreign Key", "Primary Key",
                "Duplicate Key", "Alternate Row", 1);

        // OPERATING SYSTEM
        addQuestion("Operating System",
                "Which is an example of an operating system?",
                "Java", "Windows", "HTML", "MySQL", 1);

        addQuestion("Operating System",
                "Which part manages computer resources?",
                "Operating System", "Browser",
                "Compiler", "Text Editor", 0);

        addQuestion("Operating System",
                "What does CPU stand for?",
                "Central Processing Unit",
                "Computer Personal Unit",
                "Central Program Utility",
                "Control Processing User", 0);

        // MATHEMATICS
        addQuestion("Mathematics", "What is 12 x 12?",
                "124", "144", "132", "154", 1);

        addQuestion("Mathematics", "What is the square root of 81?",
                "7", "8", "9", "10", 2);

        addQuestion("Mathematics", "What is the value of Pi approximately?",
                "2.14", "3.14", "4.14", "5.14", 1);

        // SCIENCE
        addQuestion("Science", "Which planet is known as the Red Planet?",
                "Earth", "Venus", "Mars", "Jupiter", 2);

        addQuestion("Science", "What is the chemical formula of water?",
                "CO2", "H2O", "O2", "NaCl", 1);

        addQuestion("Science", "Which gas do plants absorb?",
                "Oxygen", "Nitrogen", "Carbon dioxide",
                "Hydrogen", 2);

        // GENERAL KNOWLEDGE
        addQuestion("General Knowledge",
                "What is the capital of India?",
                "Mumbai", "Hyderabad", "New Delhi", "Chennai", 2);

        addQuestion("General Knowledge",
                "Who is known as the Father of the Nation in India?",
                "Jawaharlal Nehru", "Mahatma Gandhi",
                "Subhas Chandra Bose", "Sardar Patel", 1);

        addQuestion("General Knowledge",
                "What is the national animal of India?",
                "Lion", "Elephant", "Tiger", "Leopard", 2);

        addQuestion("General Knowledge",
                "Which is the largest ocean in the world?",
                "Indian Ocean", "Atlantic Ocean",
                "Pacific Ocean", "Arctic Ocean", 2);
    }

    // Home page
    void createHomePage() {

        JPanel home = new JPanel();
        home.setLayout(new BoxLayout(home, BoxLayout.Y_AXIS));
        home.setBorder(BorderFactory.createEmptyBorder(70, 100, 50, 100));

        JLabel title = new JLabel("QUIZ APPLICATION");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Using Java Collection Framework");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel selectLabel = new JLabel("Select Your Subject:");
        selectLabel.setFont(new Font("Arial", Font.BOLD, 18));
        selectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subjectBox = new JComboBox<>(
                questionBank.keySet().toArray(new String[0]));

        subjectBox.setMaximumSize(new Dimension(300, 40));
        subjectBox.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton startButton = new JButton("START QUIZ");
        startButton.setFont(new Font("Arial", Font.BOLD, 17));
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        startButton.addActionListener(e -> startQuiz());

        home.add(title);
        home.add(Box.createVerticalStrut(10));
        home.add(subtitle);
        home.add(Box.createVerticalStrut(50));
        home.add(selectLabel);
        home.add(Box.createVerticalStrut(15));
        home.add(subjectBox);
        home.add(Box.createVerticalStrut(30));
        home.add(startButton);

        mainPanel.add(home, "HOME");
    }

    // Quiz page
    void createQuizPage() {

        JPanel quiz = new JPanel(new BorderLayout(20, 20));
        quiz.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        progressLabel = new JLabel();
        progressLabel.setFont(new Font("Arial", Font.BOLD, 17));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(questionLabel);
        center.add(Box.createVerticalStrut(30));

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(
                    new Font("Arial", Font.PLAIN, 17));
            optionButtons[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            optionGroup.add(optionButtons[i]);
            center.add(optionButtons[i]);
            center.add(Box.createVerticalStrut(15));
        }

        JButton nextButton = new JButton("NEXT QUESTION");
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        nextButton.addActionListener(e -> nextQuestion());

        quiz.add(progressLabel, BorderLayout.NORTH);
        quiz.add(center, BorderLayout.CENTER);
        quiz.add(nextButton, BorderLayout.SOUTH);

        mainPanel.add(quiz, "QUIZ");
    }

    // Start quiz
    void startQuiz() {

        selectedSubject = (String) subjectBox.getSelectedItem();

        // Copy questions and shuffle them
        quizQuestions = new ArrayList<>(
                questionBank.get(selectedSubject));

        Collections.shuffle(quizQuestions);

        currentQuestion = 0;
        score = 0;

        displayQuestion();
        cardLayout.show(mainPanel, "QUIZ");
    }

    // Display questions
    void displayQuestion() {

        Question q = quizQuestions.get(currentQuestion);

        progressLabel.setText(
                selectedSubject + " | Question " +
                (currentQuestion + 1) + " of " +
                quizQuestions.size());

        questionLabel.setText(
                "<html>" + q.question + "</html>");

        optionGroup.clearSelection();

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(
                    (char)('A' + i) + ". " + q.options[i]);
        }
    }

    // Check answer and move to next question
    void nextQuestion() {

        int selected = -1;

        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selected = i;
                break;
            }
        }

        if (selected == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select an answer!");
            return;
        }

        if (selected == quizQuestions.get(currentQuestion).answer) {
            score++;
        }

        currentQuestion++;

        if (currentQuestion < quizQuestions.size()) {
            displayQuestion();
        } else {
            showResult();
        }
    }

    // Result page
    void createResultPage() {

        JPanel result = new JPanel();
        result.setLayout(new BoxLayout(result, BoxLayout.Y_AXIS));
        result.setBorder(BorderFactory.createEmptyBorder(
                90, 100, 50, 100));

        mainPanel.add(result, "RESULT");
    }

    void showResult() {

        JPanel result = (JPanel) mainPanel.getComponent(2);
        result.removeAll();

        JLabel title = new JLabel("QUIZ COMPLETED!");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subject = new JLabel(
                "Subject: " + selectedSubject);
        subject.setFont(new Font("Arial", Font.PLAIN, 20));
        subject.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel marks = new JLabel(
                "Your Score: " + score + " / " +
                quizQuestions.size());
        marks.setFont(new Font("Arial", Font.BOLD, 25));
        marks.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel percentage = new JLabel(
                "Percentage: " +
                (score * 100 / quizQuestions.size()) + "%");
        percentage.setFont(new Font("Arial", Font.PLAIN, 20));
        percentage.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton restartButton = new JButton("TRY ANOTHER QUIZ");
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        restartButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "HOME");
        });

        result.add(title);
        result.add(Box.createVerticalStrut(25));
        result.add(subject);
        result.add(Box.createVerticalStrut(20));
        result.add(marks);
        result.add(Box.createVerticalStrut(15));
        result.add(percentage);
        result.add(Box.createVerticalStrut(30));
        result.add(restartButton);

        result.revalidate();
        result.repaint();

        cardLayout.show(mainPanel, "RESULT");
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new QuizApplication();
        });
    }
}



