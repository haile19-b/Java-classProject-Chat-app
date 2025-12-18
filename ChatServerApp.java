import java.io.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;
import java.awt.Color;

public class ChatServerApp {

    private int port;
    private List<ChatUser> users = new ArrayList<>();
    private ServerSocket serverSocket;

    public static void main(String[] args) throws IOException {
        new ChatServerApp(12345).start();
    }

    public ChatServerApp(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Chat server running on port " + port);

        while (true) {
            Socket socket = serverSocket.accept();
            Scanner in = new Scanner(socket.getInputStream());
            String nickname = in.nextLine().replace(" ", "_").replace(",", "");

            ChatUser user = new ChatUser(socket, nickname);
            users.add(user);

            user.send("<b>Welcome to the chat, " + user + "</b>");
            broadcastUsers();

            new Thread(new ClientListener(this, user)).start();
        }
    }

    public void remove(ChatUser user) {
        users.remove(user);
        broadcastUsers();
    }

    public void broadcast(String msg, ChatUser sender) {
        for (ChatUser u : users) {
            u.send(sender + ": " + msg);
        }
    }

    public void broadcastUsers() {
        for (ChatUser u : users) {
            u.send(users.toString());
        }
    }

    public void sendPrivate(String msg, ChatUser sender, String target) {
        for (ChatUser u : users) {
            if (u.getName().equals(target)) {
                u.send("<i>Private from " + sender + ":</i> " + msg);
                sender.send("<i>Private to " + u + ":</i> " + msg);
                return;
            }
        }
        sender.send("<b>User not found</b>");
    }
}

class ClientListener implements Runnable {

    private ChatServerApp server;
    private ChatUser user;

    public ClientListener(ChatServerApp server, ChatUser user) {
        this.server = server;
        this.user = user;
    }

    public void run() {
        Scanner sc = new Scanner(user.getInput());
        while (sc.hasNextLine()) {
            String msg = sc.nextLine();

            if (msg.startsWith("@")) {
                int i = msg.indexOf(" ");
                if (i > 0) {
                    server.sendPrivate(msg.substring(i + 1), user, msg.substring(1, i));
                }
            } else if (msg.startsWith("#")) {
                user.changeColor(msg);
                server.broadcastUsers();
            } else {
                server.broadcast(msg, user);
            }
        }
        server.remove(user);
        sc.close();
    }
}

class ChatUser {

    private static int COUNT = 0;
    private PrintStream out;
    private InputStream in;
    private String name;
    private String color;

    public ChatUser(Socket socket, String name) throws IOException {
        this.out = new PrintStream(socket.getOutputStream());
        this.in = socket.getInputStream();
        this.name = name;
        this.color = ColorPalette.pick(COUNT++);
    }

    public void changeColor(String hex) {
        Pattern p = Pattern.compile("#[0-9a-fA-F]{6}");
        if (p.matcher(hex).matches()) {
            Color c = Color.decode(hex);
            double luma = 0.2126 * c.getRed() + 0.7152 * c.getGreen() + 0.0722 * c.getBlue();
            if (luma < 160) {
                color = hex;
                send("<b>Color updated</b>");
                return;
            }
        }
        send("<b>Invalid color</b>");
    }

    public void send(String msg) {
        out.println(msg);
    }

    public InputStream getInput() {
        return in;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "<span style='color:" + color + "'><b>" + name + "</b></span>";
    }
}

class ColorPalette {
    static String[] COLORS = {
        "#1abc9c", "#3498db", "#9b59b6",
        "#e67e22", "#e74c3c", "#2ecc71"
    };

    static String pick(int i) {
        return COLORS[i % COLORS.length];
    }
}
