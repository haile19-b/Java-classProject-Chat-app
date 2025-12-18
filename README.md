Java Chat Application (Mini Project)
📌 Overview

This project is a simple multi-client chat application built using Java Sockets and Multithreading. It allows multiple users to connect to a server and exchange messages in real time using either a console client or a Swing-based GUI client.

The application demonstrates core networking concepts such as:

TCP socket communication

Client–server architecture

Multithreading

Stream-based I/O

Basic GUI development with Swing

🛠️ Technologies Used

Java (JDK 8 or higher)

Java Sockets (java.net)

Multithreading

Java Swing (GUI)

No external libraries or frameworks are required.

📂 Project Structure
Java-Chat-app/
│
├── ChatServerApp.java        # Server application
├── ChatConsoleClient.java    # Console-based client
├── ChatSwingClient.java      # GUI-based client
└── README.md
⚙️ Requirements

Java JDK 8 or higher installed

Port 12345 available (can be changed in source code)

All files in the same directory (no package declaration)

Verify Java installation:

java -version
javac -version
▶️ How to Compile

Open a terminal in the project directory and run:

javac ChatServerApp.java ChatConsoleClient.java ChatSwingClient.java

If no errors appear, compilation is successful.

▶️ How to Run the Application
1️⃣ Start the Server (Required)

Run the server first:

java ChatServerApp

Expected output:

Chat server running on port 12345

Keep this terminal open.

2️⃣ Start Clients
Option A: GUI Client (Recommended)

Open a new terminal:

java ChatSwingClient

Enter a nickname when prompted

Open multiple windows to simulate multiple users

Option B: Console Client

Open a new terminal:

java ChatConsoleClient

Enter nickname

Type messages directly in the terminal

💬 Chat Features & Commands
Command	Description
Hello everyone	Public message
@username Hi	Private message
#ff5733	Change nickname color
:) :D ;)	Emoticons
❗ Common Errors & Solutions
❌ Connection refused

Server is not running

Start ChatServerApp first

❌ Address already in use

Port already occupied

Stop old server or change port number

❌ javac not recognized

Java not added to PATH

Reinstall JDK or configure environment variables

🧠 Learning Outcomes

Understanding client-server communication

Implementing multithreaded servers

Handling multiple clients concurrently

Using Swing for GUI-based applications
