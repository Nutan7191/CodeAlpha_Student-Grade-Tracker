import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatbot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private Map<String, String> knowledgeBase;
    private final String KB_FILE = "kb.txt";

    public AIChatbot() {
        // Load knowledge base from file
        knowledgeBase = loadKnowledgeBase();

        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());
    }

    private void processInput() {
        String userInput = inputField.getText().trim();
        inputField.setText("");

        if (userInput.isEmpty()) return;

        chatArea.append("You: " + userInput + "\n");

        String response;
        if (userInput.toLowerCase().startsWith("train:")) {
            // Training new Q/A
            String[] parts = userInput.substring(6).split("=", 2);
            if (parts.length == 2) {
                String question = parts[0].trim().toLowerCase();
                String answer = parts[1].trim();
                knowledgeBase.put(question, answer);
                saveKnowledgeBase();
                response = "Got it! I learned a new response.";
            } else {
                response = "Invalid training format. Use: train: question=answer";
            }
        } else {
            // Normal Q/A
            response = knowledgeBase.getOrDefault(userInput.toLowerCase(), "I don't know that yet. You can train me!");
        }

        chatArea.append("Bot: " + response + "\n\n");
    }

    private Map<String, String> loadKnowledgeBase() {
        Map<String, String> kb = new HashMap<>();
        File file = new File(KB_FILE);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split("=", 2);
                    if (parts.length == 2) {
                        kb.put(parts[0].trim().toLowerCase(), parts[1].trim());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return kb;
    }

    private void saveKnowledgeBase() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(KB_FILE))) {
            for (Map.Entry<String, String> entry : knowledgeBase.entrySet()) {
                pw.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AIChatbot bot = new AIChatbot();
            bot.setVisible(true);
        });
    }
}
