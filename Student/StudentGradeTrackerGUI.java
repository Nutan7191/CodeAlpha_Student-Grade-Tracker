import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTrackerGUI extends JFrame {
    private ArrayList<Student> students;
    private JTextArea reportArea;
    private JTextField nameInput, marksInput;

    public StudentGradeTrackerGUI() {
        students = new ArrayList<>();

        setTitle("Student Grade Tracker");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel();
        nameInput = new JTextField(10);
        marksInput = new JTextField(5);
        JButton addButton = new JButton("Add Student");
        inputPanel.add(new JLabel("Name: "));
        inputPanel.add(nameInput);
        inputPanel.add(new JLabel("Marks: "));
        inputPanel.add(marksInput);
        inputPanel.add(addButton);

        // Report area
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(reportArea);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton summaryButton = new JButton("View Summary");
        JButton exitButton = new JButton("Exit");
        buttonPanel.add(summaryButton);
        buttonPanel.add(exitButton);

        // Add components
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Action Listeners
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = nameInput.getText().trim();
                    int marks = Integer.parseInt(marksInput.getText());
                    if (name.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please enter a student name.");
                        return;
                    }
                    students.add(new Student(name, marks));
                    reportArea.append("Added: " + name + " with Marks: " + marks + "\n");
                    nameInput.setText("");
                    marksInput.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid marks.");
                }
            }
        });

        summaryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (students.isEmpty()) {
                    reportArea.append("No student records entered yet.\n");
                } else {
                    displayReport();
                }
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void displayReport() {
        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        reportArea.append("\n=== Student Report ===\n");
        for (Student s : students) {
            reportArea.append("Name: " + s.name + ", Marks: " + s.marks + "\n");
            total += s.marks;
            if (s.marks > highest) {
                highest = s.marks;
                topStudent = s.name;
            }
            if (s.marks < lowest) {
                lowest = s.marks;
                lowStudent = s.name;
            }
        }

        double average = (double) total / students.size();

        reportArea.append("\nTotal Students: " + students.size() + "\n");
        reportArea.append("Average Marks: " + average + "\n");
        reportArea.append("Topper: " + topStudent + " with " + highest + " marks\n");
        reportArea.append("Lowest Scorer: " + lowStudent + " with " + lowest + " marks\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentGradeTrackerGUI().setVisible(true);
            }
        });
    }
}
