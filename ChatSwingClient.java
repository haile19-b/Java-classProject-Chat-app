import javax.swing.*;
import javax.swing.text.html.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatSwingClient {

    private JTextPane chatArea = new JTextPane();
    private JTextField input = new JTextField();
    private PrintWriter out;
    private BufferedReader in;

    public ChatSwingClient() {
        JFrame frame = new JFrame("Mini Chat App");
        frame.setSize(720, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea.setContentType("text/html");
        chatArea.setEditable(false);

        JButton send = new JButton("Send");

        send.addActionListener(e -> sendMessage());

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);
        frame.add(input, BorderLayout.SOUTH);
        frame.add(send, BorderLayout.EAST);

        connect();

        frame.setVisible(true);
    }

    private void connect() {
        try {
            Socket socket = new Socket("localhost", 12345);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String name = JOptionPane.showInputDialog("Enter nickname:");
            out.println(name);

            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        append(msg);
                    }
                } catch (IOException ignored) {}
            }).start();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Connection failed");
        }
    }

    private void sendMessage() {
        if (!input.getText().isEmpty()) {
            out.println(input.getText());
            input.setText("");
        }
    }

    private void append(String msg) {
        HTMLDocument doc = (HTMLDocument) chatArea.getDocument();
        try {
            ((HTMLEditorKit) chatArea.getEditorKit())
                    .insertHTML(doc, doc.getLength(), msg + "<br/>", 0, 0, null);
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) {
        new ChatSwingClient();
    }
}
