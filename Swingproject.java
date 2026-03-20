import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Swingproject {
    public static void main(String[] args) {
        // Run one of the GUIs
        new LoginForm();
    }
}

// ---------------- LOGIN FORM ----------------
class LoginForm extends JFrame {
    public LoginForm() {
        setTitle("GUI APPLICATION - Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 5, 10));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginButton = new JButton("Login");
        JLabel resultLabel = new JLabel("Enter credentials");

        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);
        add(resultLabel);

        setVisible(true);
    }
}

// ---------------- TASK MANAGER ----------------
class TaskManager extends JFrame {
    DefaultListModel<String> taskListModel;
    JList<String> taskList;
    JTextField taskField;

    public TaskManager() {
        setTitle("Task Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        taskField = new JTextField();
        JButton addButton = new JButton("Add Task");
        JButton completeButton = new JButton("Mark Completed");
        JButton deleteButton = new JButton("Delete Task");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);

        add(scrollPane, BorderLayout.CENTER);
        add(taskField, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}

// ---------------- HABIT TRACKER ----------------
class HabitTracker extends JFrame {
    public HabitTracker() {
        setTitle("Habit Tracker");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JCheckBox exerciseBox = new JCheckBox("Exercise");
        JCheckBox readingBox = new JCheckBox("Reading");
        JCheckBox meditationBox = new JCheckBox("Meditation");
        JCheckBox studyBox = new JCheckBox("Study Hours");
        JLabel statusLabel = new JLabel("Track your habits and click 'Show Status'");

        add(exerciseBox);
        add(readingBox);
        add(meditationBox);
        add(studyBox);
        add(statusLabel);

        setVisible(true);
    }
}
