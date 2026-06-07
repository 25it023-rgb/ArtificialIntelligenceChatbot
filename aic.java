import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.HashMap;

class ChatBot {

    private HashMap<String, String> knowledgeBase;

    public ChatBot() {
        knowledgeBase = new HashMap<>();
        loadFAQs();
    }

    private void loadFAQs() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("faq.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("=");

                if (parts.length == 2) {
                    knowledgeBase.put(
                            parts[0].toLowerCase().trim(),
                            parts[1].trim()
                    );
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("FAQ file not found.");
        }
    }

    public String getResponse(String userInput) {

        userInput = userInput.toLowerCase().trim();

        for (String question : knowledgeBase.keySet()) {

            if (userInput.contains(question)) {
                return knowledgeBase.get(question);
            }
        }

        if (userInput.contains("name")) {
            return "I am an AI Chatbot.";
        }

        if (userInput.contains("time")) {
            return java.time.LocalTime.now().toString();
        }

        if (userInput.contains("date")) {
            return java.time.LocalDate.now().toString();
        }

        return "Sorry, I don't understand. Please ask another question.";
    }
}

public class AIChatbot extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    ChatBot bot;

    public AIChatbot() {

        bot = new ChatBot();

        setTitle("Artificial Intelligence Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! Ask me anything.\n");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userText = inputField.getText();

        if (userText.isEmpty()) {
            return;
        }

        chatArea.append("You: " + userText + "\n");

        String response = bot.getResponse(userText);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AIChatbot();
        });
    }
}